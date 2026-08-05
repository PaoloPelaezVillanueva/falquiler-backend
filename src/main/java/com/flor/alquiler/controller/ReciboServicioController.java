package com.flor.alquiler.controller;


import com.flor.alquiler.entity.ReciboServicio;
import com.flor.alquiler.service.ReciboServicioService;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/recibos-servicio")
@CrossOrigin(origins = "*")
public class ReciboServicioController {


    private final ReciboServicioService service;


    public ReciboServicioController(ReciboServicioService service){

        this.service = service;

    }


    @GetMapping
    public List<ReciboServicio> listar(){

        return service.listar();

    }


    @PostMapping
    public ReciboServicio guardar(@RequestBody ReciboServicio recibo){

        return service.guardar(recibo);

    }

    @PutMapping("/{id}")
    public ReciboServicio actualizar(@PathVariable Long id, @RequestBody ReciboServicio recibo) {
        recibo.setId(id);
        return service.guardar(recibo);
    }


    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){

        service.eliminar(id);

    }

}
