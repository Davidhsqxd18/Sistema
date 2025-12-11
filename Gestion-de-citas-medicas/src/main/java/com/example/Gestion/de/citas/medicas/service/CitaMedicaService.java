package com.example.Gestion.de.citas.medicas.service;

import com.example.Gestion.de.citas.medicas.dto.CitaMedicaDTO;
import com.example.Gestion.de.citas.medicas.entity.CitaMedica;

import java.util.List;

public interface CitaMedicaService {

    List<CitaMedica> listar();

    CitaMedica guardar(CitaMedicaDTO dto);

    CitaMedica actualizar(String id, CitaMedicaDTO dto);

    void eliminar(String id);

    List<CitaMedica> citasPorPaciente(Long idPaciente);

    List<CitaMedica> citasPorDoctor(Long idDoctor);
}
