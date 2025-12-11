package com.example.Gestion.de.citas.medicas.repository;

import com.example.Gestion.de.citas.medicas.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}

