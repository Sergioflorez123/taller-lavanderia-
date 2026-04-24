package com.lavaderia.gestion.repository;

import com.lavaderia.gestion.model.EstadoPago;
import com.lavaderia.gestion.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {
    
    List<Pago> findByOrdenId(Long ordenId);
    
    List<Pago> findByEstado(EstadoPago estado);
}