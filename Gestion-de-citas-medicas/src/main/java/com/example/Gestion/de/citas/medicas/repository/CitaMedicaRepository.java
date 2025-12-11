package com.example.Gestion.de.citas.medicas.repository;

import com.example.Gestion.de.citas.medicas.entity.CitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CitaMedicaRepository extends JpaRepository<CitaMedica, String> {

    // Todas las citas por ID del paciente
    List<CitaMedica> findByPaciente_IdPaciente(Long idPaciente);

    // Todas las citas por ID del doctor
    List<CitaMedica> findByDoctor_IdDoctor(Long idDoctor);
}
