package com.lavaderia.gestion.controller;

import com.lavaderia.gestion.dto.VehiculoRequestDTO;
import com.lavaderia.gestion.dto.VehiculoResponseDTO;
import com.lavaderia.gestion.model.Vehiculo;
import com.lavaderia.gestion.service.VehiculoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {
    
    private final VehiculoService vehiculoService;
    
    public VehiculoController(VehiculoService vehiculoService) {
        this.vehiculoService = vehiculoService;
    }
    
    @PostMapping
    public ResponseEntity<VehiculoResponseDTO> crearVehiculo(@RequestBody VehiculoRequestDTO dto, @RequestParam Long clienteId) {
        Vehiculo vehiculo = toEntity(dto);
        Vehiculo vehiculoCreado = vehiculoService.crearVehiculo(vehiculo, clienteId);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(vehiculoCreado));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<VehiculoResponseDTO> actualizarVehiculo(@PathVariable Long id, @RequestBody VehiculoRequestDTO dto) {
        Vehiculo vehiculo = toEntity(dto);
        Vehiculo vehiculoActualizado = vehiculoService.actualizarVehiculo(id, vehiculo);
        return ResponseEntity.ok(toResponseDTO(vehiculoActualizado));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<VehiculoResponseDTO> obtenerVehiculo(@PathVariable Long id) {
        Vehiculo vehiculo = vehiculoService.obtenerVehiculo(id);
        return ResponseEntity.ok(toResponseDTO(vehiculo));
    }
    
    @GetMapping
    public ResponseEntity<List<VehiculoResponseDTO>> listarVehiculos() {
        List<Vehiculo> vehiculos = vehiculoService.listarVehiculos();
        List<VehiculoResponseDTO> dtos = vehiculos.stream().map(this::toResponseDTO).toList();
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<VehiculoResponseDTO>> listarVehiculosPorCliente(@PathVariable Long clienteId) {
        List<Vehiculo> vehiculos = vehiculoService.listarVehiculosPorCliente(clienteId);
        List<VehiculoResponseDTO> dtos = vehiculos.stream().map(this::toResponseDTO).toList();
        return ResponseEntity.ok(dtos);
    }
    
    private Vehiculo toEntity(VehiculoRequestDTO dto) {
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca(dto.getPlaca());
        vehiculo.setMarca(dto.getMarca());
        vehiculo.setModelo(dto.getModelo());
        vehiculo.setColor(dto.getColor());
        vehiculo.setTipo(dto.getTipo());
        return vehiculo;
    }
    
    private VehiculoResponseDTO toResponseDTO(Vehiculo vehiculo) {
        VehiculoResponseDTO dto = new VehiculoResponseDTO();
        dto.setId(vehiculo.getId());
        dto.setPlaca(vehiculo.getPlaca());
        dto.setMarca(vehiculo.getMarca());
        dto.setModelo(vehiculo.getModelo());
        dto.setColor(vehiculo.getColor());
        dto.setTipo(vehiculo.getTipo());
        return dto;
    }
}