package com.lavaderia.gestion.service;

import com.lavaderia.gestion.model.Cliente;
import com.lavaderia.gestion.model.Vehiculo;
import com.lavaderia.gestion.repository.ClienteRepository;
import com.lavaderia.gestion.repository.VehiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VehiculoService {
    
    private final VehiculoRepository vehiculoRepository;
    private final ClienteRepository clienteRepository;
    
    public VehiculoService(VehiculoRepository vehiculoRepository, ClienteRepository clienteRepository) {
        this.vehiculoRepository = vehiculoRepository;
        this.clienteRepository = clienteRepository;
    }
    
    public Vehiculo crearVehiculo(Vehiculo vehiculo, Long clienteId) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + clienteId));
        
        vehiculo.setCliente(cliente);
        return vehiculoRepository.save(vehiculo);
    }
    
    public Vehiculo actualizarVehiculo(Long id, Vehiculo vehiculoActualizado) {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado con ID: " + id));
        
        vehiculo.setPlaca(vehiculoActualizado.getPlaca());
        vehiculo.setMarca(vehiculoActualizado.getMarca());
        vehiculo.setModelo(vehiculoActualizado.getModelo());
        vehiculo.setColor(vehiculoActualizado.getColor());
        vehiculo.setTipo(vehiculoActualizado.getTipo());
        
        return vehiculoRepository.save(vehiculo);
    }
    
    @Transactional(readOnly = true)
    public Vehiculo obtenerVehiculo(Long id) {
        return vehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado con ID: " + id));
    }
    
    @Transactional(readOnly = true)
    public List<Vehiculo> listarVehiculos() {
        return vehiculoRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public List<Vehiculo> listarVehiculosPorCliente(Long clienteId) {
        return vehiculoRepository.findByClienteId(clienteId);
    }
    
    @Transactional(readOnly = true)
    public Optional<Vehiculo> buscarPorPlaca(String placa) {
        return vehiculoRepository.findByPlaca(placa);
    }
    
    @Transactional(readOnly = true)
    public boolean existeVehiculo(Long id) {
        return vehiculoRepository.existsById(id);
    }
}