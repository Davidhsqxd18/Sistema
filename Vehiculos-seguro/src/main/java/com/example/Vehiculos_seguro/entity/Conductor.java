package com.example.Vehiculos_seguro.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Conductor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idConductor")
    private Long idConductor;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "licencia", unique = true, nullable = false)
    private String licencia;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "direccion")
    private String direccion;

    @Column(name = "activo")
    private Boolean activo = true;

    // Relación 1-1 con Vehiculo
    @OneToOne(mappedBy = "conductor")
    @JsonIgnore
    private Vehiculo vehiculo;
}