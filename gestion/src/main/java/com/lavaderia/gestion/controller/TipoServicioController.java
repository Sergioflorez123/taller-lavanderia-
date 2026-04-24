package com.lavaderia.gestion.controller;

import com.lavaderia.gestion.dto.TipoServicioRequestDTO;
import com.lavaderia.gestion.dto.TipoServicioResponseDTO;
import com.lavaderia.gestion.model.TipoServicio;
import com.lavaderia.gestion.service.TipoServicioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-servicio")
public class TipoServicioController {
    
    private final TipoServicioService tipoServicioService;
    
    public TipoServicioController(TipoServicioService tipoServicioService) {
        this.tipoServicioService = tipoServicioService;
    }
    
    @PostMapping
    public ResponseEntity<TipoServicioResponseDTO> crearTipoServicio(@RequestBody TipoServicioRequestDTO dto) {
        TipoServicio tipo = toEntity(dto);
        TipoServicio tipoCreado = tipoServicioService.crearTipoServicio(tipo);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(tipoCreado));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TipoServicioResponseDTO> actualizarTipoServicio(@PathVariable Long id, @RequestBody TipoServicioRequestDTO dto) {
        TipoServicio tipo = toEntity(dto);
        TipoServicio tipoActualizado = tipoServicioService.actualizarTipoServicio(id, tipo);
        return ResponseEntity.ok(toResponseDTO(tipoActualizado));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TipoServicioResponseDTO> obtenerTipoServicio(@PathVariable Long id) {
        TipoServicio tipo = tipoServicioService.obtenerTipoServicio(id);
        return ResponseEntity.ok(toResponseDTO(tipo));
    }
    
    @GetMapping
    public ResponseEntity<List<TipoServicioResponseDTO>> listarTipoServicios() {
        List<TipoServicio> tipos = tipoServicioService.listarTipoServicios();
        List<TipoServicioResponseDTO> dtos = tipos.stream().map(this::toResponseDTO).toList();
        return ResponseEntity.ok(dtos);
    }
    
    private TipoServicio toEntity(TipoServicioRequestDTO dto) {
        TipoServicio tipo = new TipoServicio();
        tipo.setNombre(dto.getNombre());
        tipo.setDescripcion(dto.getDescripcion());
        tipo.setTipoCalculo(dto.getTipoCalculo());
        tipo.setPrecioBase(dto.getPrecioBase());
        return tipo;
    }
    
    private TipoServicioResponseDTO toResponseDTO(TipoServicio tipo) {
        TipoServicioResponseDTO dto = new TipoServicioResponseDTO();
        dto.setId(tipo.getId());
        dto.setNombre(tipo.getNombre());
        dto.setDescripcion(tipo.getDescripcion());
        dto.setTipoCalculo(tipo.getTipoCalculo());
        dto.setPrecioBase(tipo.getPrecioBase());
        dto.setActivo(tipo.getActivo());
        return dto;
    }
}