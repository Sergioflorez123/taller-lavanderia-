package com.lavaderia.gestion.dto;

public class ServicioRequestDTO {
    private Long tipoServicioId;
    private Long vehiculoId;
    private String notas;
    
    public ServicioRequestDTO() {
    }
    
    public Long getTipoServicioId() {
        return tipoServicioId;
    }
    
    public void setTipoServicioId(Long tipoServicioId) {
        this.tipoServicioId = tipoServicioId;
    }
    
    public Long getVehiculoId() {
        return vehiculoId;
    }
    
    public void setVehiculoId(Long vehiculoId) {
        this.vehiculoId = vehiculoId;
    }
    
    public String getNotas() {
        return notas;
    }
    
    public void setNotas(String notas) {
        this.notas = notas;
    }
}