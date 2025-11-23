package com.example.Vehiculos_seguro.repository;

import com.example.Vehiculos_seguro.entity.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    boolean existsByPlaca(String placa);

    Optional<Vehiculo> findByidVehiculo(Long idVehiculo);
    Optional<Vehiculo> findByPlaca(String placa);

}
