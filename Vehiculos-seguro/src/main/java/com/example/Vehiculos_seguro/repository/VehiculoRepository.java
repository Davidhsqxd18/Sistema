package com.example.Vehiculos_seguro.repository;

import com.example.Vehiculos_seguro.entity.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
    Optional<Vehiculo> findByIdVehiculo(Long idVehiculo);

    Optional<Vehiculo> findByPlaca(String placa);

    boolean existsByPlaca(String placa);
}