package com.lavaderia.gestion.controller;

import com.lavaderia.gestion.dto.*;
import com.lavaderia.gestion.model.*;
import com.lavaderia.gestion.service.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenController {
    
    private final OrdenService ordenService;
    private final PagoService pagoService;
    
    public OrdenController(OrdenService ordenService, PagoService pagoService) {
        this.ordenService = ordenService;
        this.pagoService = pagoService;
    }
    
    @PostMapping
    public ResponseEntity<OrdenResponseDTO> crearOrden(@RequestBody OrdenRequestDTO dto) {
        Orden orden = new Orden();
        orden.setNotas(dto.getNotas());
        
        Orden ordenCreada = ordenService.crearOrden(orden, dto.getVehiculoId());
        
        if (dto.getServicios() != null && !dto.getServicios().isEmpty()) {
            for (ServicioRequestDTO servDTO : dto.getServicios()) {
                ordenCreada = ordenService.agregarServicio(
                        ordenCreada.getId(), 
                        servDTO.getTipoServicioId(), 
                        servDTO.getVehiculoId(),
                        servDTO.getNotas()
                );
            }
        }
        
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(ordenCreada));
    }
    
    @PostMapping("/{ordenId}/servicios")
    public ResponseEntity<OrdenDetalleDTO> agregarServicio(@PathVariable Long ordenId, @RequestBody ServicioRequestDTO dto) {
        Orden orden = ordenService.agregarServicio(ordenId, dto.getTipoServicioId(), dto.getVehiculoId(), dto.getNotas());
        return ResponseEntity.ok(toDetalleDTO(orden));
    }
    
    @PutMapping("/{id}/estado")
    public ResponseEntity<OrdenDetalleDTO> cambiarEstado(@PathVariable Long id, @RequestParam EstadoOrden estado) {
        Orden orden = ordenService.cambiarEstado(id, estado);
        return ResponseEntity.ok(toDetalleDTO(orden));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OrdenResponseDTO> obtenerOrden(@PathVariable Long id) {
        Orden orden = ordenService.obtenerOrden(id);
        return ResponseEntity.ok(toResponseDTO(orden));
    }
    
    @GetMapping("/{id}/detalle")
    public ResponseEntity<OrdenDetalleDTO> obtenerDetalleOrden(@PathVariable Long id) {
        Orden orden = ordenService.obtenerOrden(id);
        return ResponseEntity.ok(toDetalleDTO(orden));
    }
    
    @GetMapping
    public ResponseEntity<List<OrdenResponseDTO>> listarOrdenes() {
        List<Orden> ordenes = ordenService.listarOrdenes();
        List<OrdenResponseDTO> dtos = ordenes.stream().map(this::toResponseDTO).toList();
        return ResponseEntity.ok(dtos);
    }
    
    @GetMapping("/estado")
    public ResponseEntity<List<OrdenResponseDTO>> listarOrdenesPorEstado(@RequestParam EstadoOrden estado) {
        List<Orden> ordenes = ordenService.listarOrdenesPorEstado(estado);
        List<OrdenResponseDTO> dtos = ordenes.stream().map(this::toResponseDTO).toList();
        return ResponseEntity.ok(dtos);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<OrdenResponseDTO> cancelarOrden(@PathVariable Long id) {
        Orden orden = ordenService.cancelarOrden(id);
        return ResponseEntity.ok(toResponseDTO(orden));
    }
    
    private OrdenResponseDTO toResponseDTO(Orden orden) {
        OrdenResponseDTO dto = new OrdenResponseDTO();
        dto.setId(orden.getId());
        dto.setEstado(orden.getEstado());
        dto.setFechaCreacion(orden.getFechaCreacion());
        dto.setTotal(orden.getTotal());
        dto.setNotas(orden.getNotas());
        
        if (orden.getVehiculo() != null) {
            VehiculoResponseDTO vehiculoDTO = new VehiculoResponseDTO();
            vehiculoDTO.setId(orden.getVehiculo().getId());
            vehiculoDTO.setPlaca(orden.getVehiculo().getPlaca());
            vehiculoDTO.setMarca(orden.getVehiculo().getMarca());
            vehiculoDTO.setModelo(orden.getVehiculo().getModelo());
            vehiculoDTO.setColor(orden.getVehiculo().getColor());
            vehiculoDTO.setTipo(orden.getVehiculo().getTipo());
            dto.setVehiculo(vehiculoDTO);
        }
        
        return dto;
    }
    
    private OrdenDetalleDTO toDetalleDTO(Orden orden) {
        OrdenDetalleDTO dto = new OrdenDetalleDTO();
        dto.setId(orden.getId());
        dto.setEstado(orden.getEstado());
        dto.setFechaCreacion(orden.getFechaCreacion());
        dto.setFechaActualizacion(orden.getFechaActualizacion());
        dto.setTotal(orden.getTotal());
        dto.setNotas(orden.getNotas());
        
        if (orden.getVehiculo() != null) {
            VehiculoResponseDTO vehiculoDTO = new VehiculoResponseDTO();
            vehiculoDTO.setId(orden.getVehiculo().getId());
            vehiculoDTO.setPlaca(orden.getVehiculo().getPlaca());
            vehiculoDTO.setMarca(orden.getVehiculo().getMarca());
            vehiculoDTO.setModelo(orden.getVehiculo().getModelo());
            vehiculoDTO.setColor(orden.getVehiculo().getColor());
            vehiculoDTO.setTipo(orden.getVehiculo().getTipo());
            dto.setVehiculo(vehiculoDTO);
        }
        
        List<OrdenServicioDTO> serviciosDTO = orden.getOrdenServicios().stream()
                .map(os -> {
                    OrdenServicioDTO osDTO = new OrdenServicioDTO();
                    osDTO.setId(os.getId());
                    osDTO.setPrecioUnitario(os.getPrecioUnitario());
                    osDTO.setCantidad(os.getCantidad());
                    osDTO.setSubtotal(os.getSubtotal());
                    if (os.getServicio() != null && os.getServicio().getTipoServicio() != null) {
                        osDTO.setTipoServicio(os.getServicio().getTipoServicio().getNombre());
                    }
                    if (os.getServicio() != null && os.getServicio().getVehiculo() != null) {
                        osDTO.setVehiculo(os.getServicio().getVehiculo().getPlaca());
                    }
                    return osDTO;
                })
                .toList();
        dto.setServicios(serviciosDTO);
        
        List<Pago> pagos = pagoService.listarPagosPorOrden(orden.getId());
        List<PagoResponseDTO> pagosDTO = pagos.stream()
                .map(p -> {
                    PagoResponseDTO pDTO = new PagoResponseDTO();
                    pDTO.setId(p.getId());
                    pDTO.setMonto(p.getMonto());
                    pDTO.setFechaPago(p.getFechaPago());
                    pDTO.setMetodoPago(p.getMetodoPago());
                    pDTO.setReferencia(p.getReferencia());
                    pDTO.setEstado(p.getEstado());
                    return pDTO;
                })
                .toList();
        dto.setPagos(pagosDTO);
        
        return dto;
    }
}