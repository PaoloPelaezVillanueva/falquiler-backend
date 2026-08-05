package com.flor.alquiler.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name="alquileres")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Alquiler {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String piso;

    private Double montoMensual;

    private String estado;


    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
}
