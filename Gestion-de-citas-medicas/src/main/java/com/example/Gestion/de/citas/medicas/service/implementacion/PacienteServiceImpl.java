package com.example.Gestion.de.citas.medicas.service.implementacion;

import com.example.Gestion.de.citas.medicas.entity.Paciente;
import com.example.Gestion.de.citas.medicas.repository.PacienteRepository;
import com.example.Gestion.de.citas.medicas.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public List<Paciente> listar() {
        return pacienteRepository.findAll();
    }

    @Override
    public Paciente guardar(Paciente p) {
        return pacienteRepository.save(p);
    }

    @Override
    public Paciente actualizar(Long id, Paciente nuevo) {
        Paciente p = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        p.setNombre(nuevo.getNombre());
        p.setDocumento(nuevo.getDocumento());
        p.setTelefono(nuevo.getTelefono());
        p.setCorreo(nuevo.getCorreo());
        p.setDireccion(nuevo.getDireccion());

        return pacienteRepository.save(p);
    }

    @Override
    public void eliminar(Long id) {
        pacienteRepository.deleteById(id);
    }
}

