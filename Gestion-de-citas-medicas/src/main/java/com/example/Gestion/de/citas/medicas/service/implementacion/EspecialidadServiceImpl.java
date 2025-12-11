package com.example.Gestion.de.citas.medicas.service.implementacion;

import com.example.Gestion.de.citas.medicas.entity.Especialidad;
import com.example.Gestion.de.citas.medicas.repository.EspecialidadRepository;
import com.example.Gestion.de.citas.medicas.service.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspecialidadServiceImpl implements EspecialidadService {

    @Autowired
    private EspecialidadRepository repo;

    @Override
    public List<Especialidad> listar() {
        return repo.findAll();
    }

    @Override
    public List<Especialidad> listarConLimite(int limit) {
        return repo.findAll().stream().limit(limit).toList();
    }

    @Override
    public Especialidad guardar(Especialidad esp) {
        return repo.save(esp);
    }

    @Override
    public Especialidad actualizar(String id, Especialidad nueva) {
        Especialidad e = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Especialidad no encontrada"));

        e.setNombre(nueva.getNombre());
        e.setDescripcion(nueva.getDescripcion());

        return repo.save(e);
    }

    @Override
    public void eliminar(String id) {
        repo.deleteById(id);
    }
}
