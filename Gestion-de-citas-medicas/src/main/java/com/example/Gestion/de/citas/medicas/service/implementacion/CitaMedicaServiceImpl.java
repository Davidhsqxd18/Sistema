package com.example.Gestion.de.citas.medicas.service.implementacion;

import com.example.Gestion.de.citas.medicas.dto.CitaMedicaDTO;
import com.example.Gestion.de.citas.medicas.entity.CitaMedica;
import com.example.Gestion.de.citas.medicas.entity.Paciente;
import com.example.Gestion.de.citas.medicas.entity.Doctor;
import com.example.Gestion.de.citas.medicas.repository.CitaMedicaRepository;
import com.example.Gestion.de.citas.medicas.repository.PacienteRepository;
import com.example.Gestion.de.citas.medicas.repository.DoctorRepository;
import com.example.Gestion.de.citas.medicas.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaMedicaServiceImpl implements CitaMedicaService {

    @Autowired
    private CitaMedicaRepository repo;

    @Autowired
    private PacienteRepository pacienteRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    @Override
    public List<CitaMedica> listar() {
        return repo.findAll();
    }

    @Override
    public CitaMedica guardar(CitaMedicaDTO dto) {

        Paciente p = pacienteRepo.findById(dto.getIdPaciente())
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        Doctor d = doctorRepo.findById(dto.getIdDoctor())
                .orElseThrow(() -> new RuntimeException("Doctor no encontrado"));

        CitaMedica c = new CitaMedica();
        c.setIdCita(dto.getIdCita());
        c.setFecha(dto.getFecha());
        c.setHora(dto.getHora());
        c.setMotivo(dto.getMotivo());
        c.setPaciente(p);
        c.setDoctor(d);

        return repo.save(c);
    }

    @Override
    public CitaMedica actualizar(String id, CitaMedicaDTO dto) {

        CitaMedica c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));

        Paciente p = pacienteRepo.findById(dto.getIdPaciente())
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        Doctor d = doctorRepo.findById(dto.getIdDoctor())
                .orElseThrow(() -> new RuntimeException("Doctor no encontrado"));

        c.setFecha(dto.getFecha());
        c.setHora(dto.getHora());
        c.setMotivo(dto.getMotivo());
        c.setPaciente(p);
        c.setDoctor(d);

        return repo.save(c);
    }

    @Override
    public void eliminar(String id) {
        repo.deleteById(id);
    }

    @Override
    public List<CitaMedica> citasPorPaciente(Long idPaciente) {
        return repo.findByPaciente_IdPaciente(idPaciente);
    }

    @Override
    public List<CitaMedica> citasPorDoctor(Long idDoctor) {
        return repo.findByDoctor_IdDoctor(idDoctor);
    }
}
