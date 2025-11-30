package com.example.Vehiculos_seguro.repository;

import com.example.Vehiculos_seguro.entity.Conductor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ConductorRepository extends JpaRepository<Conductor, Long> {
    Optional<Conductor> findByLicencia(String licencia);

    List<Conductor> findByActivoTrue();

    boolean existsByLicencia(String licencia);
}