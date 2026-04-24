package com.lavaderia.gestion.repository;

import com.lavaderia.gestion.model.Orden;
import com.lavaderia.gestion.model.EstadoOrden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdenRepository extends JpaRepository<Orden, Long> {
    
    List<Orden> findByEstado(EstadoOrden estado);
    
    List<Orden> findByVehiculoId(Long vehiculoId);
}