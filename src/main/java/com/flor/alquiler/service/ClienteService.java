package com.flor.alquiler.service;

import com.flor.alquiler.entity.Cliente;
import com.flor.alquiler.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;


    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }


    public List<Cliente> listar() {
        return repository.findAll();
    }


    public Cliente guardar(Cliente cliente) {
        if (cliente.getNombre() == null || cliente.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre completo es obligatorio.");
        }
        if (cliente.getTelefono() == null || !cliente.getTelefono().matches("^[0-9+() -]{7,20}$")) {
            throw new IllegalArgumentException("Ingresa un número de teléfono válido.");
        }
        String telefono = cliente.getTelefono().trim();
        boolean duplicado = cliente.getId() == null
                ? repository.existsByTelefono(telefono)
                : repository.existsByTelefonoAndIdNot(telefono, cliente.getId());
        if (duplicado) throw new IllegalArgumentException("Ya existe una persona registrada con ese teléfono.");
        cliente.setNombre(cliente.getNombre().trim());
        cliente.setTelefono(telefono);
        return repository.save(cliente);
    }


    public Cliente buscar(Long id) {
        return repository.findById(id).orElse(null);
    }


    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
