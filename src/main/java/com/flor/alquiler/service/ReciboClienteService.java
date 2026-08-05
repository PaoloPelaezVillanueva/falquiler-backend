package com.flor.alquiler.service;


import com.flor.alquiler.entity.ReciboCliente;
import com.flor.alquiler.repository.ReciboClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ReciboClienteService {


    private final ReciboClienteRepository repository;


    public ReciboClienteService(ReciboClienteRepository repository){

        this.repository = repository;

    }



    public List<ReciboCliente> listar(){

        return repository.findAll();

    }



    public ReciboCliente guardar(ReciboCliente recibo){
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
