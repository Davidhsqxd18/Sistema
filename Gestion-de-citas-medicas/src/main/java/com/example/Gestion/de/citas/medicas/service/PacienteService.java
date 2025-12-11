package com.example.Gestion.de.citas.medicas.service;

import com.example.Gestion.de.citas.medicas.entity.Paciente;

import java.util.List;

public interface PacienteService {


        List<Paciente> listar();

        Paciente guardar(Paciente p);

        Paciente actualizar(Long id, Paciente nuevo);

        void eliminar(Long id);
    }


