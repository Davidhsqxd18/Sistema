package com.example.Vehiculos_seguro.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idVehiculo")
    private Long idVehiculo;

    @Column(name = "placa",length = 6,nullable = false) // para dar un limite de 6 lectras o numero para la placa y nullable para que cuando se registre un vehiculo no se vaya sin placa o vacio
    private String placa;

    @Column(name = "marca")
    private String marca;

    @Column(name = "modelo")
    private String modelo;

    @Column(name = "año",nullable = false)
    private Integer ano;

    @Column(name = "color")
    private String color;

    @OneToOne
    @JoinColumn(name = "idConductor")
    private Conductor conductor;

}
