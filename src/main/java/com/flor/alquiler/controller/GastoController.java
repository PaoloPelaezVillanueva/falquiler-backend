package com.flor.alquiler.controller;

import com.flor.alquiler.entity.Gasto;
import com.flor.alquiler.service.GastoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gastos")
@CrossOrigin(origins = "*")
public class GastoController {


    private final GastoService service;


    public GastoController(GastoService service) {
        this.service = service;
    }


    @GetMapping
    public List<Gasto> listar(){
        return service.listar();
    }


    @GetMapping("/{id}")
    public Gasto buscar(@PathVariable Long id){
        return service.buscar(id);
    }


    @PostMapping
    public Gasto guardar(@RequestBody Gasto gasto){
        return service.guardar(gasto);
    }

    @PutMapping("/{id}")
    public Gasto actualizar(@PathVariable Long id, @RequestBody Gasto gasto) {
        gasto.setId(id);
        return service.guardar(gasto);
    }


    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
