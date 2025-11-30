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
        return vehiculoRepository.findById(idVehiculo);
    }

    @Override
    public Optional<Vehiculo> obtenerVehiculoPorPlaca(String placa) {
        return vehiculoRepository.findByPlaca(placa);
    }

    @Override
    public Vehiculo guardarVehiculo(Vehiculo vehiculo) {
        return vehiculoRepository.save(vehiculo);
    }

    @Override
    public Vehiculo actualizarVehiculo(Long idVehiculo, Vehiculo vehiculo) {
        Optional<Vehiculo> vehiculoExistente = vehiculoRepository.findById(idVehiculo);
        if (vehiculoExistente.isPresent()) {
            Vehiculo vehiculoActual = vehiculoExistente.get();
            vehiculoActual.setPlaca(vehiculo.getPlaca());
            vehiculoActual.setMarca(vehiculo.getMarca());
            vehiculoActual.setModelo(vehiculo.getModelo());
            vehiculoActual.setAno(vehiculo.getAno());
            vehiculoActual.setColor(vehiculo.getColor());
            vehiculoActual.setConductor(vehiculo.getConductor());
            return vehiculoRepository.save(vehiculoActual);
        }
        return null;
    }

    @Override
    public void eliminarVehiculo(Long idVehiculo) {
        vehiculoRepository.deleteById(idVehiculo);
    }

    @Override
    public boolean existeVehiculoPorPlaca(String placa) {
        return vehiculoRepository.existsByPlaca(placa);
    }
}