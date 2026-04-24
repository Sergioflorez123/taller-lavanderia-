package com.lavaderia.gestion.dto;

import com.lavaderia.gestion.model.TipoCalculo;
import java.math.BigDecimal;

public class TipoServicioResponseDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private TipoCalculo tipoCalculo;
    private BigDecimal precioBase;
    private Boolean activo;
    
    public TipoServicioResponseDTO() {
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public TipoCalculo getTipoCalculo() {
        return tipoCalculo;
    }
    
    public void setTipoCalculo(TipoCalculo tipoCalculo) {
        this.tipoCalculo = tipoCalculo;
    }
    
    public BigDecimal getPrecioBase() {
        return precioBase;
    }
    
    public void setPrecioBase(BigDecimal precioBase) {
        this.precioBase = precioBase;
    }
    
    public Boolean getActivo() {
        return activo;
    }
    
    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}