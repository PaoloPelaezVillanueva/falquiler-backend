package com.flor.alquiler.service;

import com.flor.alquiler.entity.Gasto;
import com.flor.alquiler.repository.GastoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GastoService {

    private final GastoRepository repository;


    public GastoService(GastoRepository repository) {
        this.repository = repository;
    }


    public List<Gasto> listar(){
        return repository.findAll();
    }


    public Gasto guardar(Gasto gasto){
        return repository.save(gasto);
    }


    public Gasto buscar(Long id){
        return repository.findById(id).orElse(null);
    }


    public void eliminar(Long id){
        repository.deleteById(id);
    }
}