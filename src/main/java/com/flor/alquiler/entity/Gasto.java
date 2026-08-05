package com.flor.alquiler.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name="gastos")
@Data
public class Gasto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String responsable;

    private String categoria;

    private String descripcion;

    private Double monto;

    private LocalDate fecha;
}