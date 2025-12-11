package com.example.Gestion.de.citas.medicas.dto;

import lombok.Data;

@Data
public class CitaMedicaDTO {

    private String idCita;

    // IDs necesarios para relacionar
    private Long idPaciente;
    private Long idDoctor;

    private String fecha;
    private String hora;
    private String motivo;
}
