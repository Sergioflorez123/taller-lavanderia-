package com.lavaderia.gestion.service;

import com.lavaderia.gestion.model.TipoServicio;
import com.lavaderia.gestion.repository.TipoServicioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TipoServicioService {
    
    private final TipoServicioRepository tipoServicioRepository;
    
    public TipoServicioService(TipoServicioRepository tipoServicioRepository) {
        this.tipoServicioRepository = tipoServicioRepository;
    }
    
    public TipoServicio crearTipoServicio(TipoServicio tipoServicio) {
        tipoServicio.setActivo(true);
        return tipoServicioRepository.save(tipoServicio);
    }
    
    public TipoServicio actualizarTipoServicio(Long id, TipoServicio tipoActualizado) {
        TipoServicio tipo = tipoServicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de servicio no encontrado con ID: " + id));
        
        tipo.setNombre(tipoActualizado.getNombre());
        tipo.setDescripcion(tipoActualizado.getDescripcion());
        tipo.setTipoCalculo(tipoActualizado.getTipoCalculo());
        tipo.setPrecioBase(tipoActualizado.getPrecioBase());
        
        return tipoServicioRepository.save(tipo);
    }
    
    @Transactional(readOnly = true)
    public TipoServicio obtenerTipoServicio(Long id) {
        return tipoServicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de servicio no encontrado con ID: " + id));
    }
    
    @Transactional(readOnly = true)
    public List<TipoServicio> listarTipoServicios() {
        return tipoServicioRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Optional<TipoServicio> buscarPorNombre(String nombre) {
        return tipoServicioRepository.findByNombre(nombre);
    }
    
    @Transactional(readOnly = true)
    public boolean existeTipoServicio(Long id) {
        return tipoServicioRepository.existsById(id);
    }
}