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
public class OrdenService {
    
    private final OrdenRepository ordenRepository;
    private final OrdenServicioRepository ordenServicioRepository;
    private final VehiculoRepository vehiculoRepository;
    private final ServicioRepository servicioRepository;
    private final TipoServicioRepository tipoServicioRepository;
    
    public OrdenService(OrdenRepository ordenRepository,
                        OrdenServicioRepository ordenServicioRepository,
                        VehiculoRepository vehiculoRepository,
                        ServicioRepository servicioRepository,
                        TipoServicioRepository tipoServicioRepository) {
        this.ordenRepository = ordenRepository;
        this.ordenServicioRepository = ordenServicioRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.servicioRepository = servicioRepository;
        this.tipoServicioRepository = tipoServicioRepository;
    }
    
    public Orden crearOrden(Orden orden, Long vehiculoId) {
        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado con ID: " + vehiculoId));
        
        orden.setVehiculo(vehiculo);
        orden.setEstado(EstadoOrden.REGISTRADA);
        orden.setFechaCreacion(LocalDateTime.now());
        orden.setFechaActualizacion(LocalDateTime.now());
        orden.setTotal(BigDecimal.ZERO);
        
        return ordenRepository.save(orden);
    }
    
    public Orden agregarServicio(Long ordenId, Long tipoId, Long vehiculoId, String notas) {
        Orden orden = ordenRepository.findById(ordenId)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada con ID: " + ordenId));
        
        if (orden.getEstado() == EstadoOrden.CANCELADA || orden.getEstado() == EstadoOrden.ENTREGADA) {
            throw new RuntimeException("No se puede agregar servicios a una orden cancelada o entregada");
        }
        
        TipoServicio tipo = tipoServicioRepository.findById(tipoId)
                .orElseThrow(() -> new RuntimeException("Tipo de servicio no encontrado"));
        
        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
        
        BigDecimal precio = calcularPrecio(tipo.getId(), vehiculo.getId(), null);
        
        Servicio servicio = new Servicio();
        servicio.setTipoServicio(tipo);
        servicio.setVehiculo(vehiculo);
        servicio.setPrecio(precio);
        servicio.setNotas(notas);
        servicio.setFechaRegistro(LocalDateTime.now());
        servicio = servicioRepository.save(servicio);
        
        OrdenServicio ordenServicio = new OrdenServicio();
        ordenServicio.setOrden(orden);
        ordenServicio.setServicio(servicio);
        ordenServicio.setPrecioUnitario(precio);
        ordenServicio.setCantidad(1);
        ordenServicio.calcularSubtotal();
        
        orden.addOrdenServicio(ordenServicio);
        orden.setFechaActualizacion(LocalDateTime.now());
        
        orden = ordenRepository.save(orden);
        
        calcularTotalOrden(ordenId);
        
        return orden;
    }
    
    public Orden cambiarEstado(Long ordenId, EstadoOrden nuevoEstado) {
        Orden orden = ordenRepository.findById(ordenId)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada con ID: " + ordenId));
        
        validarCambioEstado(orden.getEstado(), nuevoEstado);
        
        orden.setEstado(nuevoEstado);
        orden.setFechaActualizacion(LocalDateTime.now());
        
        return ordenRepository.save(orden);
    }
    
    private void validarCambioEstado(EstadoOrden estadoActual, EstadoOrden nuevoEstado) {
        if (estadoActual == EstadoOrden.CANCELADA) {
            throw new RuntimeException("No se puede cambiar el estado de una orden cancelada");
        }
        
        if (estadoActual == EstadoOrden.ENTREGADA) {
            throw new RuntimeException("No se puede cambiar el estado de una orden entregada");
        }
        
        boolean transicionValida = switch (estadoActual) {
            case REGISTRADA -> nuevoEstado == EstadoOrden.EN_PROCESO || nuevoEstado == EstadoOrden.CANCELADA;
            case EN_PROCESO -> nuevoEstado == EstadoOrden.FINALIZADA || nuevoEstado == EstadoOrden.CANCELADA;
            case FINALIZADA -> nuevoEstado == EstadoOrden.ENTREGADA || nuevoEstado == EstadoOrden.CANCELADA;
            case ENTREGADA -> false;
            case CANCELADA -> false;
        };
        
        if (!transicionValida) {
            throw new RuntimeException("Transición de estado inválida: " + estadoActual + " -> " + nuevoEstado);
        }
    }
    
    @Transactional(readOnly = true)
    public Orden obtenerOrden(Long id) {
        return ordenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada con ID: " + id));
    }
    
    @Transactional(readOnly = true)
    public List<Orden> listarOrdenes() {
        return ordenRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<Orden> listarOrdenesPorEstado(EstadoOrden estado) {
        return ordenRepository.findByEstado(estado);
    }
    
    public Orden cancelarOrden(Long ordenId) {
        return cambiarEstado(ordenId, EstadoOrden.CANCELADA);
    }
    
    public BigDecimal calcularTotalOrden(Long ordenId) {
        Orden orden = ordenRepository.findById(ordenId)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));
        
        BigDecimal total = orden.getOrdenServicios().stream()
                .map(OrdenServicio::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        orden.setTotal(total);
        ordenRepository.save(orden);
        
        return total;
    }
    
    @Transactional(readOnly = true)
    public BigDecimal obtenerSaldoPendiente(Long ordenId) {
        Orden orden = ordenRepository.findById(ordenId)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));
        
        BigDecimal totalOrden = orden.getTotal() != null ? orden.getTotal() : BigDecimal.ZERO;
        
        return totalOrden;
    }
    
    private BigDecimal calcularPrecio(Long tipoId, Long vehiculoId, BigDecimal precioPersonalizado) {
        TipoServicio tipo = tipoServicioRepository.findById(tipoId)
                .orElseThrow(() -> new RuntimeException("Tipo de servicio no encontrado"));
        
        if (precioPersonalizado != null && tipo.getTipoCalculo() == TipoCalculo.PERSONALIZADO) {
            return precioPersonalizado;
        }
        
        switch (tipo.getTipoCalculo()) {
            case FIJO:
                return tipo.getPrecioBase();
            case POR_TIPO_VEHICULO:
                Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                        .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
                BigDecimal multiplicador = switch (vehiculo.getTipo()) {
                    case SEDAN -> BigDecimal.ONE;
                    case SUV -> new BigDecimal("1.3");
                    case CAMIONETA -> new BigDecimal("1.5");
                    case MOTOCICLETA -> new BigDecimal("0.7");
                };
                return tipo.getPrecioBase().multiply(multiplicador);
            case PERSONALIZADO:
                return tipo.getPrecioBase();
            default:
                return tipo.getPrecioBase();
        }
    }
}