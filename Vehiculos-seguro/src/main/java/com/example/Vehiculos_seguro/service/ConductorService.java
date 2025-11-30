package com.example.Vehiculos_seguro.service;

import com.example.Vehiculos_seguro.entity.Conductor;
import java.util.List;
import java.util.Optional;

public interface ConductorService {

    // Obtener todos los conductores
    List<Conductor> obtenerTodosLosConductores();

    // Obtener conductor por ID
    Optional<Conductor> obtenerConductorPorId(Long idConductor);

    // Obtener conductor por licencia
    Optional<Conductor> obtenerConductorPorLicencia(String licencia);

    // Guardar nuevo conductor
    Conductor guardarConductor(Conductor conductor);

    // Actualizar conductor existente
    Conductor actualizarConductor(Long idConductor, Conductor conductor);

    // Eliminar conductor
    void eliminarConductor(Long idConductor);

    // Verificar si existe conductor por licencia
    boolean existeConductorPorLicencia(String licencia);
}