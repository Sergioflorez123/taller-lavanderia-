package com.lavaderia.gestion.dto;

import com.lavaderia.gestion.model.MetodoPago;
import java.math.BigDecimal;

public class PagoRequestDTO {
    private BigDecimal monto;
    private MetodoPago metodoPago;
    private String referencia;
    
    public PagoRequestDTO() {
    }
    
    public BigDecimal getMonto() {
        return monto;
    }
    
    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
    
    public MetodoPago getMetodoPago() {
        return metodoPago;
    }
    
    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }
    
    public String getReferencia() {
        return referencia;
    }
    
    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }
}