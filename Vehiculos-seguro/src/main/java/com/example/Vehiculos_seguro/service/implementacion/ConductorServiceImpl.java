package com.example.Vehiculos_seguro.service.implementacion;

import com.example.Vehiculos_seguro.entity.Conductor;
import com.example.Vehiculos_seguro.repository.ConductorRepository;
import com.example.Vehiculos_seguro.service.ConductorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ConductorServiceImpl implements ConductorService {

    @Autowired
    private ConductorRepository conductorRepository;

    @Override
    public List<Conductor> obtenerTodosLosConductores() {
        return conductorRepository.findAll();
    }

    @Override
    public Optional<Conductor> obtenerConductorPorId(Long idConductor) {
        return conductorRepository.findById(idConductor);
    }

    @Override
    public Optional<Conductor> obtenerConductorPorLicencia(String licencia) {
        return conductorRepository.findByLicencia(licencia);
    }

    @Override
    public Conductor guardarConductor(Conductor conductor) {
        return conductorRepository.save(conductor);
    }

    @Override
    public Conductor actualizarConductor(Long idConductor, Conductor conductor) {
        Optional<Conductor> conductorExistente = conductorRepository.findById(idConductor);
        if (conductorExistente.isPresent()) {
            Conductor conductorActual = conductorExistente.get();
            conductorActual.setNombre(conductor.getNombre());
            conductorActual.setLicencia(conductor.getLicencia());
            conductorActual.setTelefono(conductor.getTelefono());
            conductorActual.setDireccion(conductor.getDireccion());
            conductorActual.setActivo(conductor.getActivo());
            return conductorRepository.save(conductorActual);
        }
        return null;
    }

    @Override
    public void eliminarConductor(Long idConductor) {
        conductorRepository.deleteById(idConductor);
    }

    @Override
    public boolean existeConductorPorLicencia(String licencia) {
        return conductorRepository.existsByLicencia(licencia);
    }
}