package com.lavaderia.gestion.controller;

import com.lavaderia.gestion.dto.PagoRequestDTO;
import com.lavaderia.gestion.dto.PagoResponseDTO;
import com.lavaderia.gestion.model.Pago;
import com.lavaderia.gestion.service.PagoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {
    
    private final PagoService pagoService;
    
    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }
    
    @PostMapping("/orden/{ordenId}")
    public ResponseEntity<PagoResponseDTO> registrarPago(@PathVariable Long ordenId, @RequestBody PagoRequestDTO dto) {
        Pago pago = new Pago();
        pago.setMonto(dto.getMonto());
        pago.setMetodoPago(dto.getMetodoPago());
        pago.setReferencia(dto.getReferencia());
        
        Pago pagoRegistrado = pagoService.registrarPago(ordenId, pago);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(pagoRegistrado));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PagoResponseDTO> obtenerPago(@PathVariable Long id) {
        Pago pago = pagoService.obtenerPago(id);
        return ResponseEntity.ok(toResponseDTO(pago));
    }
    
    @GetMapping("/orden/{ordenId}")
    public ResponseEntity<List<PagoResponseDTO>> listarPagosPorOrden(@PathVariable Long ordenId) {
        List<Pago> pagos = pagoService.listarPagosPorOrden(ordenId);
        List<PagoResponseDTO> dtos = pagos.stream().map(this::toResponseDTO).toList();
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping
    public ResponseEntity<List<PagoResponseDTO>> listarPagos() {
        List<Pago> pagos = pagoService.listarPagos();
        List<PagoResponseDTO> dtos = pagos.stream().map(this::toResponseDTO).toList();
        return ResponseEntity.ok(dtos);
    }
    
    private PagoResponseDTO toResponseDTO(Pago pago) {
        PagoResponseDTO dto = new PagoResponseDTO();
        dto.setId(pago.getId());
        dto.setMonto(pago.getMonto());
        dto.setFechaPago(pago.getFechaPago());
        dto.setMetodoPago(pago.getMetodoPago());
        dto.setReferencia(pago.getReferencia());
        dto.setEstado(pago.getEstado());
        return dto;
    }
}