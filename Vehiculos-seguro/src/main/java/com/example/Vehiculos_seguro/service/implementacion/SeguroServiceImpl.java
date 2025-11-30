package com.example.Vehiculos_seguro.service.implementacion;

import com.example.Vehiculos_seguro.entity.Seguro;
import com.example.Vehiculos_seguro.repository.SeguroRepository;
import com.example.Vehiculos_seguro.service.SeguroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SeguroServiceImpl implements SeguroService {

    @Autowired
    private SeguroRepository seguroRepository;

    @Override
    public List<Seguro> obtenerTodosLosSeguros() {
        return seguroRepository.findAll();
    }

    @Override
    public Optional<Seguro> obtenerSeguroPorId(String idSeguro) {
        return seguroRepository.findById(idSeguro);
    }

    @Override
    public List<Seguro> obtenerSegurosPorVehiculo(Long idVehiculo) {
        return seguroRepository.findByVehiculoIdVehiculo(idVehiculo);
    }

    @Override
    public Seguro guardarSeguro(Seguro seguro) {
        return seguroRepository.save(seguro);
    }

    @Override
    public Seguro actualizarSeguro(String idSeguro, Seguro seguro) {
        Optional<Seguro> seguroExistente = seguroRepository.findById(idSeguro);
        if (seguroExistente.isPresent()) {
            Seguro seguroActual = seguroExistente.get();
            seguroActual.setVehiculo(seguro.getVehiculo());
            seguroActual.setCompañía(seguro.getCompañía());
            seguroActual.setNumeroPoliza(seguro.getNumeroPoliza());
            seguroActual.setFechaInicio(seguro.getFechaInicio());
            seguroActual.setFechaVencimiento(seguro.getFechaVencimiento());
            return seguroRepository.save(seguroActual);
        }
        return null;
    }

    @Override
    public void eliminarSeguro(String idSeguro) {
        seguroRepository.deleteById(idSeguro);
    }

    @Override
    public boolean existeSeguroPorNumeroPoliza(String numeroPoliza) {
        return seguroRepository.existsByNumeroPoliza(numeroPoliza);
    }
}