package com.example.Gestion.de.citas.medicas.repository;

import com.example.Gestion.de.citas.medicas.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}
