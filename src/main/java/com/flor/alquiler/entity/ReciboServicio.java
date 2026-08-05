package com.flor.alquiler.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name="recibos_servicio")
@Data
public class ReciboServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String servicio;

    private String mes;

    private Double monto;

    private LocalDate fechaPago;

}
