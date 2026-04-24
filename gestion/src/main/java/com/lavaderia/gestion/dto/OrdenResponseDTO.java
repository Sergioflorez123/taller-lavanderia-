package com.lavaderia.gestion.dto;

import com.lavaderia.gestion.model.EstadoOrden;
import java.math.BigDecimal;

public class OrdenResponseDTO {
    private Long id;
    private VehiculoResponseDTO vehiculo;
    private EstadoOrden estado;
    private java.time.LocalDateTime fechaCreacion;
    private BigDecimal total;
    private String notas;
    
    public OrdenResponseDTO() {
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public VehiculoResponseDTO getVehiculo() {
        return vehiculo;
    }
    
    public void setVehiculo(VehiculoResponseDTO vehiculo) {
        this.vehiculo = vehiculo;
    }
    
    public EstadoOrden getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoOrden estado) {
        this.estado = estado;
    }
    
    public java.time.LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
    
    public void setFechaCreacion(java.time.LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    public BigDecimal getTotal() {
        return total;
    }
    
    public void setTotal(BigDecimal total) {
        this.total = total;
    }
    
    public String getNotas() {
        return notas;
    }
    
    public void setNotas(String notas) {
        this.notas = notas;
    }
}