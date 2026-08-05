package com.flor.alquiler.service;


import com.flor.alquiler.entity.ReciboCliente;
import com.flor.alquiler.entity.Cliente;
import com.flor.alquiler.repository.ClienteRepository;
import com.flor.alquiler.repository.ReciboClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ReciboClienteService {


    private final ReciboClienteRepository repository;
    private final ClienteRepository clienteRepository;


    public ReciboClienteService(ReciboClienteRepository repository, ClienteRepository clienteRepository){

        this.repository = repository;
        this.clienteRepository = clienteRepository;

    }



    public List<ReciboCliente> listar(){

        return repository.findAll();

    }



    public ReciboCliente guardar(ReciboCliente recibo){
        if (recibo.getCliente() == null || recibo.getCliente().getId() == null) {
            throw new IllegalArgumentException("Selecciona un inquilino válido.");
        }

        Cliente cliente = clienteRepository.findById(recibo.getCliente().getId())
                .orElseThrow(() -> new IllegalArgumentException("El inquilino seleccionado no existe."));
        recibo.setCliente(cliente);

        ReciboCliente guardado = repository.save(recibo);

        // El número se asigna a partir del ID de la base de datos para evitar duplicados.
        if (guardado.getNumeroRecibo() == null || guardado.getNumeroRecibo().isBlank()) {
            guardado.setNumeroRecibo(String.format("PAGO-%06d", guardado.getId()));
            guardado = repository.save(guardado);
        }

        return guardado;

    }



    public void eliminar(Long id){

        repository.deleteById(id);

    }


}
