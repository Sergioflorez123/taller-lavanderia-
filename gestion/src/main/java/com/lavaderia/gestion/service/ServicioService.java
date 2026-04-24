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
public class ServicioService {
    
    private final ServicioRepository servicioRepository;
    private final TipoServicioRepository tipoServicioRepository;
    private final VehiculoRepository vehiculoRepository;
    
    public ServicioService(ServicioRepository servicioRepository, 
                           TipoServicioRepository tipoServicioRepository,
                           VehiculoRepository vehiculoRepository) {
        this.servicioRepository = servicioRepository;
        this.tipoServicioRepository = tipoServicioRepository;
        this.vehiculoRepository = vehiculoRepository;
    }
    
    public Servicio crearServicio(Servicio servicio, Long tipoId, Long vehiculoId) {
        TipoServicio tipo = tipoServicioRepository.findById(tipoId)
                .orElseThrow(() -> new RuntimeException("Tipo de servicio no encontrado con ID: " + tipoId));
        
        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado con ID: " + vehiculoId));
        
        BigDecimal precio = calcularPrecio(tipoId, vehiculoId, null);
        servicio.setTipoServicio(tipo);
        servicio.setVehiculo(vehiculo);
        servicio.setPrecio(precio);
        servicio.setFechaRegistro(LocalDateTime.now());
        
        return servicioRepository.save(servicio);
    }
    
    @Transactional(readOnly = true)
    public Servicio obtenerServicio(Long id) {
        return servicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado con ID: " + id));
    }
    
    @Transactional(readOnly = true)
    public List<Servicio> listarServicios() {
        return servicioRepository.findAll();
    }
    
    public BigDecimal calcularPrecio(Long tipoId, Long vehiculoId, BigDecimal precioPersonalizado) {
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
                return calcularPrecioPorTipo(vehiculo.getTipo(), tipo.getPrecioBase());
            case PERSONALIZADO:
                return tipo.getPrecioBase();
            default:
                return tipo.getPrecioBase();
        }
    }
    
    private BigDecimal calcularPrecioPorTipo(TipoVehiculo tipoVehiculo, BigDecimal precioBase) {
        BigDecimal multiplicador = switch (tipoVehiculo) {
            case SEDAN -> BigDecimal.ONE;
            case SUV -> new BigDecimal("1.3");
            case CAMIONETA -> new BigDecimal("1.5");
            case MOTOCICLETA -> new BigDecimal("0.7");
        };
        return precioBase.multiply(multiplicador);
    }
}