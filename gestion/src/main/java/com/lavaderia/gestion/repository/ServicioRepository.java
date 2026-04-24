package com.lavaderia.gestion.repository;

import com.lavaderia.gestion.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServicioRepository extends JpaRepository<Servicio, Long> {
    
    List<Servicio> findByVehiculoId(Long vehiculoId);
}