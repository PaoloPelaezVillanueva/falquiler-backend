package com.flor.alquiler.controller;


import com.flor.alquiler.entity.ReciboCliente;
import com.flor.alquiler.service.ReciboClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/recibos")
@CrossOrigin(origins = "*")
public class ReciboClienteController {


    private final ReciboClienteService service;


    public ReciboClienteController(ReciboClienteService service){

        this.service = service;

    }



    @GetMapping
    public List<ReciboCliente> listar(){

        return service.listar();

    }



    @PostMapping
    public ReciboCliente guardar(@RequestBody ReciboCliente recibo){

        return service.guardar(recibo);

    }

    @PutMapping("/{id}")
    public ReciboCliente actualizar(@PathVariable Long id, @RequestBody ReciboCliente recibo) {
        recibo.setId(id);
        return service.guardar(recibo);
    }



    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){

        service.eliminar(id);

    }

}
