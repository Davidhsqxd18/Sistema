package com.example.Gestion.de.citas.medicas.service;

import com.example.Gestion.de.citas.medicas.entity.Especialidad;
import java.util.List;

public interface EspecialidadService {

    List<Especialidad> listar();

    List<Especialidad> listarConLimite(int limit);

    Especialidad guardar(Especialidad esp);

    Especialidad actualizar(String id, Especialidad nueva);

    void eliminar(String id);
}
