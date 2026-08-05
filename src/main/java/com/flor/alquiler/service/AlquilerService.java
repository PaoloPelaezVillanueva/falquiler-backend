package com.flor.alquiler.service;

import com.flor.alquiler.entity.Alquiler;
import com.flor.alquiler.repository.AlquilerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlquilerService {


    private final AlquilerRepository repository;


    public AlquilerService(AlquilerRepository repository) {
        this.repository = repository;
    }


    public List<Alquiler> listar(){
        return repository.findAll();
    }


    public Alquiler guardar(Alquiler alquiler){
        return repository.save(alquiler);
    }


    public Alquiler buscar(Long id){
        return repository.findById(id).orElse(null);
    }


    public void eliminar(Long id){
        repository.deleteById(id);
    }

}