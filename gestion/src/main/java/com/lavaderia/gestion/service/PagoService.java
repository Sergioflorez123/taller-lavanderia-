package com.lavaderia.gestion.service;

import com.lavaderia.gestion.model.*;
import com.lavaderia.gestion.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class PagoService {
    
    private final PagoRepository pagoRepository;
    private final OrdenRepository ordenRepository;
    
    public PagoService(PagoRepository pagoRepository, OrdenRepository ordenRepository) {
        this.pagoRepository = pagoRepository;
        this.ordenRepository = ordenRepository;
    }
    
    public Pago registrarPago(Long ordenId, Pago pago) {
        Orden orden = ordenRepository.findById(ordenId)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada con ID: " + ordenId));
        
        if (!validarMontoPago(pago.getMonto(), ordenId)) {
            throw new RuntimeException("Monto inválido: debe ser mayor a 0 y menor o igual al saldo pendiente");
        }
        
        BigDecimal saldoPendiente = orden.getTotal();
        List<Pago> pagosExistentes = pagoRepository.findByOrdenId(ordenId);
        BigDecimal totalPagado = pagosExistentes.stream()
                .filter(p -> p.getEstado() == EstadoPago.COMPLETADO)
                .map(Pago::getMonto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal nuevoTotalPagado = totalPagado.add(pago.getMonto());
        if (nuevoTotalPagado.compareTo(orden.getTotal()) > 0) {
            throw new RuntimeException("El monto total de pagos excede el total de la orden");
        }
        
        pago.setOrden(orden);
        pago.setFechaPago(LocalDateTime.now());
        pago.setEstado(EstadoPago.COMPLETADO);
        
        return pagoRepository.save(pago);
    }
    
    @Transactional(readOnly = true)
    public Pago obtenerPago(Long id) {
        return pagoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pago no encontrado con ID: " + id));
    }
    
    @Transactional(readOnly = true)
    public List<Pago> listarPagosPorOrden(Long ordenId) {
        return pagoRepository.findByOrdenId(ordenId);
    }
    
    @Transactional(readOnly = true)
    public List<Pago> listarPagos() {
        return pagoRepository.findAll();
    }
    
    public boolean validarMontoPago(BigDecimal monto, Long ordenId) {
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        
        Orden orden = ordenRepository.findById(ordenId)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));
        
        BigDecimal totalOrden = orden.getTotal() != null ? orden.getTotal() : BigDecimal.ZERO;
        List<Pago> pagosExistentes = pagoRepository.findByOrdenId(ordenId);
        BigDecimal totalPagado = pagosExistentes.stream()
                .filter(p -> p.getEstado() == EstadoPago.COMPLETADO)
                .map(Pago::getMonto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal saldoPendiente = totalOrden.subtract(totalPagado);
        
        return monto.compareTo(saldoPendiente) <= 0;
    }
    
    @Transactional(readOnly = true)
    public boolean existeOrden(Long id) {
        return ordenRepository.existsById(id);
    }
}