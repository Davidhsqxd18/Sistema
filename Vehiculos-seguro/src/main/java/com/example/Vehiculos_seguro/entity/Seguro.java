package com.example.Vehiculos_seguro.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Seguro {
    @Id
    @Column(name = "idSeguro")
    private String idSeguro;

    // Relación Muchos-a-Uno con Vehiculo
    @ManyToOne
    @JoinColumn(name = "idVehiculo", nullable = false)
    private Vehiculo vehiculo;

    @Column(name = "compañía", nullable = false)
    private String compañía;

    @Column(name = "numeroPoliza", unique = true, nullable = false)
    private String numeroPoliza;

    @Column(name = "fechaInicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fechaVencimiento", nullable = false)
    private LocalDate fechaVencimiento;
}