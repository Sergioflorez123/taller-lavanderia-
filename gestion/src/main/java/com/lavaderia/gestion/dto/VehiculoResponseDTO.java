package com.lavaderia.gestion.dto;

import com.lavaderia.gestion.model.TipoVehiculo;

public class VehiculoResponseDTO {
    private Long id;
    private String placa;
    private String marca;
    private String modelo;
    private String color;
    private TipoVehiculo tipo;
    
    public VehiculoResponseDTO() {
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getPlaca() {
        return placa;
    }
    
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    public TipoVehiculo getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoVehiculo tipo) {
        this.tipo = tipo;
    }
}