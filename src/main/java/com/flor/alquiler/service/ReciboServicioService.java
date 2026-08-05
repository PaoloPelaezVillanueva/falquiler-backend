package com.flor.alquiler.service;

import com.flor.alquiler.entity.ReciboServicio;
import com.flor.alquiler.repository.ReciboServiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ReciboServicioService {


    private final ReciboServiceRepository repository;


    public ReciboServicioService(ReciboServiceRepository repository){

        this.repository = repository;

    }



    public List<ReciboServicio> listar(){

        return repository.findAll();

    }



    public ReciboServicio guardar(ReciboServicio recibo){
        return repository.save(recibo);

    }



    public ReciboServicio buscarPorId(Long id){

        return repository.findById(id)
                .orElse(null);

    }



    public void eliminar(Long id){

        repository.deleteById(id);

    }


}
