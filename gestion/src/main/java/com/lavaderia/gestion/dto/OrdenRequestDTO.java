package com.lavaderia.gestion.dto;

import com.lavaderia.gestion.model.EstadoOrden;
import java.math.BigDecimal;
import java.util.List;

public class OrdenRequestDTO {
    private Long vehiculoId;
    private String notas;
    private List<ServicioRequestDTO> servicios;
    
    public OrdenRequestDTO() {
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
    
    public List<ServicioRequestDTO> getServicios() {
        return servicios;
    }
    
    public void setServicios(List<ServicioRequestDTO> servicios) {
        this.servicios = servicios;
    }
}