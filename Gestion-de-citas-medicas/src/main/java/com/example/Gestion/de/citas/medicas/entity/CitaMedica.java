package com.example.Gestion.de.citas.medicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CitaMedica {
    @Id
    @Column(name = "IdCita")
    private String idCita;

    //Muchos a uno (M - 1) – Muchas citas <-> Un paciente:
    @ManyToOne
    @JoinColumn(name = "idPaciente")
    private Paciente paciente;

    //Muchos a uno (M - 1) – Muchas citas <-> Un doctor:
    @ManyToOne
    @JoinColumn(name = "idDoctor")
    private Doctor doctor;

    @Column(name = "Fecha")
    private String fecha;

    @Column(name = "Hora")
    private String hora;

    @Column(name = "Motivo")
    private String motivo;
}
