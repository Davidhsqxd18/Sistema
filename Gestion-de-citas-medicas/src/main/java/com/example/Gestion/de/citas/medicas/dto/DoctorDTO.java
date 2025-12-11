package com.example.Gestion.de.citas.medicas.dto;

import lombok.Data;

@Data
public class DoctorDTO {

    private String nombre;
    private String tarjetaProfesional;
    private String telefono;
    private String correo;

    // Solo enviamos el ID de la Especialidad
    private String idEspecialidad;
}
