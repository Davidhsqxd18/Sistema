package com.example.Vehiculos_seguro.service;

import com.example.Vehiculos_seguro.entity.Vehiculo;
import java.util.List;
import java.util.Optional;

public interface VehiculoService {

    // Obtener todos los vehículos
    List<Vehiculo> obtenerTodosLosVehiculos();

    // Obtener vehículo por ID
    Optional<Vehiculo> obtenerVehiculoPorId(Long idVehiculo);

    // Obtener vehículo por placa
    Optional<Vehiculo> obtenerVehiculoPorPlaca(String placa);

    // Guardar nuevo vehículo
    Vehiculo guardarVehiculo(Vehiculo vehiculo);

    // Actualizar vehículo existente
    Vehiculo actualizarVehiculo(Long idVehiculo, Vehiculo vehiculo);

    // Eliminar vehículo
    void eliminarVehiculo(Long idVehiculo);

    // Verificar si existe vehículo por placa
    boolean existeVehiculoPorPlaca(String placa);
}