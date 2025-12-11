package com.example.Gestion.de.citas.medicas.service.implementacion;

import com.example.Gestion.de.citas.medicas.dto.DoctorDTO;
import com.example.Gestion.de.citas.medicas.entity.Doctor;
import com.example.Gestion.de.citas.medicas.entity.Especialidad;
import com.example.Gestion.de.citas.medicas.repository.DoctorRepository;
import com.example.Gestion.de.citas.medicas.repository.EspecialidadRepository;
import com.example.Gestion.de.citas.medicas.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepo;

    @Autowired
    private EspecialidadRepository especialidadRepo;

    @Override
    public List<Doctor> listar() {
        return doctorRepo.findAll();
    }
    @Override
    public Doctor guardar(DoctorDTO dto) {

        Especialidad esp = especialidadRepo.findById(dto.getIdEspecialidad())
                .orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));

        Doctor d = new Doctor();
        d.setNombre(dto.getNombre());
        d.setTarjetaProfesional(dto.getTarjetaProfesional());
        d.setTelefono(dto.getTelefono());
        d.setCorreo(dto.getCorreo());
        d.setEspecialidad(esp);

        return doctorRepo.save(d);
    }

    @Override
    public Doctor actualizar(Long id, DoctorDTO dto) {

        Doctor d = doctorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor no encontrado"));

        Especialidad esp = especialidadRepo.findById(dto.getIdEspecialidad())
                .orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));

        d.setNombre(dto.getNombre());
        d.setTarjetaProfesional(dto.getTarjetaProfesional());
        d.setTelefono(dto.getTelefono());
        d.setCorreo(dto.getCorreo());
        d.setEspecialidad(esp);

        return doctorRepo.save(d);
    }

    @Override
    public void eliminar(Long id) {
        doctorRepo.deleteById(id);
    }
}

