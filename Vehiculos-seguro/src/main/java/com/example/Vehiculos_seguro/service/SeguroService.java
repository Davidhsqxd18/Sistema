package com.example.Vehiculos_seguro.service;

import com.example.Vehiculos_seguro.entity.Seguro;
import java.util.List;
import java.util.Optional;

public interface SeguroService {

    // Obtener todos los seguros
    List<Seguro> obtenerTodosLosSeguros();

    // Obtener seguro por ID
    Optional<Seguro> obtenerSeguroPorId(String idSeguro);

    // Obtener seguros por vehículo
    List<Seguro> obtenerSegurosPorVehiculo(Long idVehiculo);

    // Guardar nuevo seguro
    Seguro guardarSeguro(Seguro seguro);

    // Actualizar seguro existente
    Seguro actualizarSeguro(String idSeguro, Seguro seguro);

    // Eliminar seguro
    void eliminarSeguro(String idSeguro);

    // Verificar si existe seguro por número de póliza
    boolean existeSeguroPorNumeroPoliza(String numeroPoliza);
}