package com.flor.alquiler.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name="recibos_cliente")
@Data
public class ReciboCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String numeroRecibo;

    private LocalDate fecha;


    private Double monto;


    private String concepto;

    // Mes y año al que corresponde el pago, por ejemplo: 2026-08.
    private String periodo;

    private String estado;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @PrePersist
    void completarDatos() {
        if (fecha == null) fecha = LocalDate.now();
        if (estado == null || estado.isBlank()) estado = "Pagado";
        if (concepto == null || concepto.isBlank()) concepto = "Alquiler mensual";
    }
}
