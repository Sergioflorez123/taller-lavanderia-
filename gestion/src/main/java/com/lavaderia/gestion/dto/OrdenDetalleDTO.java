package com.lavaderia.gestion.dto;

import com.lavaderia.gestion.model.EstadoOrden;
import java.math.BigDecimal;
import java.util.List;

public class OrdenDetalleDTO {
    private Long id;
    private VehiculoResponseDTO vehiculo;
    private EstadoOrden estado;
    private java.time.LocalDateTime fechaCreacion;
    private java.time.LocalDateTime fechaActualizacion;
    private BigDecimal total;
    private String notas;
    private List<OrdenServicioDTO> servicios;
    private List<PagoResponseDTO> pagos;
    
    public OrdenDetalleDTO() {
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
    
    public java.time.LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }
    
    public void setFechaActualizacion(java.time.LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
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
    
    public List<OrdenServicioDTO> getServicios() {
        return servicios;
    }
    
    public void setServicios(List<OrdenServicioDTO> servicios) {
        this.servicios = servicios;
    }
    
    public List<PagoResponseDTO> getPagos() {
        return pagos;
    }
    
    public void setPagos(List<PagoResponseDTO> pagos) {
        this.pagos = pagos;
    }
}