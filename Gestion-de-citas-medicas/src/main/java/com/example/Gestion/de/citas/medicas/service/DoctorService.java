package com.example.Gestion.de.citas.medicas.service;

import com.example.Gestion.de.citas.medicas.dto.DoctorDTO;
import com.example.Gestion.de.citas.medicas.entity.Doctor;
import java.util.List;

public interface DoctorService {

    List<Doctor> listar();

    Doctor guardar(DoctorDTO dto);

    Doctor actualizar(Long id, DoctorDTO dto);

    void eliminar(Long id);
}
