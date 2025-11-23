package com.example.Vehiculos_seguro.service.implementacion;

import com.example.Vehiculos_seguro.entity.Vehiculo;
import com.example.Vehiculos_seguro.repository.VehiculoRepository;
import com.example.Vehiculos_seguro.service.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehiculoServiceImpl implements VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Override
    public List<Vehiculo> obtenerTodosLosVehiculos() {
        return vehiculoRepository.findAll();
    }

    @Override
    public Optional<Vehiculo> obtenerVehiculoPorId(Long idVehiculo) {
        return vehiculoRepository.findByidVehiculo(idVehiculo);
    }

    @Override
    public Optional<Vehiculo> obtenerVehiculoPorPlaca(String placa) {
        return vehiculoRepository.findByPlaca(placa);
    }

    @Override
    public Vehiculo guardarVehiculo(Vehiculo vehiculo) {
        // Validar que no exista otro vehículo con la misma placa
        if (vehiculoRepository.existsByPlaca(vehiculo.getPlaca())) {
            throw new RuntimeException("Ya existe un vehículo con la placa: " + vehiculo.getPlaca());
        }
        return vehiculoRepository.save(vehiculo);
    }

    @Override
    public Vehiculo actualizarVehiculo(Long idVehiculo, Vehiculo vehiculoActualizado) {
        try {
            // Buscar el vehículo existente
            Vehiculo vehiculoExistente = vehiculoRepository.findById(idVehiculo)
                    .orElseThrow(() -> new Exception("Vehículo con ID " + idVehiculo + " no encontrado"));

            // Actualizar campos
            vehiculoExistente.setPlaca(vehiculoActualizado.getPlaca());
            vehiculoExistente.setMarca(vehiculoActualizado.getMarca());
            vehiculoExistente.setModelo(vehiculoActualizado.getModelo());
            vehiculoExistente.setAno(vehiculoActualizado.getAno());
            vehiculoExistente.setColor(vehiculoActualizado.getColor());

            return vehiculoRepository.save(vehiculoExistente);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void eliminarVehiculo(Long idVehiculo) {
        try {
            // Verificar que el vehículo existe antes de eliminar
            Vehiculo vehiculoExistente = vehiculoRepository.findById(idVehiculo)
                    .orElseThrow(() -> new Exception("Vehículo con ID " + idVehiculo + " no encontrado"));

            vehiculoRepository.deleteById(idVehiculo);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public boolean existeVehiculoPorPlaca(String placa) {
        return vehiculoRepository.existsByPlaca(placa);
    }
}
