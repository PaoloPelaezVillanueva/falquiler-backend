package com.flor.alquiler.controller;

import com.flor.alquiler.entity.Alquiler;
import com.flor.alquiler.service.AlquilerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alquileres")
@CrossOrigin(origins = "*")
public class AlquilerController {


    private final AlquilerService service;


    public AlquilerController(AlquilerService service) {
        this.service = service;
    }


    @GetMapping
    public List<Alquiler> listar(){
        return service.listar();
    }


    @GetMapping("/{id}")
    public Alquiler buscar(@PathVariable Long id){
        return service.buscar(id);
    }


    @PostMapping
    public Alquiler guardar(@RequestBody Alquiler alquiler){
        return service.guardar(alquiler);
    }

    @PutMapping("/{id}")
    public Alquiler actualizar(@PathVariable Long id, @RequestBody Alquiler alquiler) {
        alquiler.setId(id);
        return service.guardar(alquiler);
    }


    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }

}
