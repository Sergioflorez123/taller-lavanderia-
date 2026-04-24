package com.lavaderia.gestion.repository;

import com.lavaderia.gestion.model.TipoServicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TipoServicioRepository extends JpaRepository<TipoServicio, Long> {
    
    List<TipoServicio> findByActivo(Boolean activo);
    
    Optional<TipoServicio> findByNombre(String nombre);
}