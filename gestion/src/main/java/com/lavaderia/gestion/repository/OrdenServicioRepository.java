package com.lavaderia.gestion.repository;

import com.lavaderia.gestion.model.OrdenServicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdenServicioRepository extends JpaRepository<OrdenServicio, Long> {
    
    List<OrdenServicio> findByOrdenId(Long ordenId);
    
    void deleteByOrdenId(Long ordenId);
}