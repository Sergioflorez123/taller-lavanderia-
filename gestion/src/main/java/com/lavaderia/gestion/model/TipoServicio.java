package com.lavaderia.gestion.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tipos_servicio")
public class TipoServicio {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nombre;
    
    private String descripcion;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_calculo")
    private TipoCalculo tipoCalculo;
    
    @Column(name = "precio_base", precision = 10, scale = 2)
    private BigDecimal precioBase;
    
    @Column(nullable = false)
    private Boolean activo = true;
    
    public TipoServicio() {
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