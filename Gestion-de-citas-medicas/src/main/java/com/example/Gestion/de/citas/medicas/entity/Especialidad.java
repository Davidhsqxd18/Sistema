package com.example.Gestion.de.citas.medicas.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Especialidad {
    @Id
    @Column(name = "idEspecialidad")
    private String idEspecialidad;

    @Column(name = "Nombre_de_Especialidad")
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;
}
