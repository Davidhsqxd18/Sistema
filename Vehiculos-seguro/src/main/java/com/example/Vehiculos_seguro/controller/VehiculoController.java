package com.example.Vehiculos_seguro.controller;

import com.example.Vehiculos_seguro.entity.Vehiculo;
import com.example.Vehiculos_seguro.entity.Conductor;
import com.example.Vehiculos_seguro.service.VehiculoService;
import com.example.Vehiculos_seguro.service.ConductorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    @Autowired
    private ConductorService conductorService;

    @GetMapping
    public ResponseEntity<List<Vehiculo>> obtenerTodosLosVehiculos() {
        List<Vehiculo> vehiculos = vehiculoService.obtenerTodosLosVehiculos();
        return ResponseEntity.ok(vehiculos);
    }

    @GetMapping("/{idVehiculo}")
    public ResponseEntity<Vehiculo> obtenerVehiculoPorId(@PathVariable Long idVehiculo) {
        Optional<Vehiculo> vehiculo = vehiculoService.obtenerVehiculoPorId(idVehiculo);
        return vehiculo.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/placa/{placa}")
    public ResponseEntity<Vehiculo> obtenerVehiculoPorPlaca(@PathVariable String placa) {
        Optional<Vehiculo> vehiculo = vehiculoService.obtenerVehiculoPorPlaca(placa);
        return vehiculo.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> guardarVehiculo(@RequestBody Vehiculo vehiculo) {
        Map<String, String> errorResponse = new HashMap<>();

        // Validar campos obligatorios
        if (vehiculo.getPlaca() == null || vehiculo.getPlaca().trim().isEmpty()) {
            errorResponse.put("error", "La placa es obligatoria");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        if (vehiculo.getMarca() == null || vehiculo.getMarca().trim().isEmpty()) {
            errorResponse.put("error", "La marca es obligatoria");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        if (vehiculo.getModelo() == null || vehiculo.getModelo().trim().isEmpty()) {
            errorResponse.put("error", "El modelo es obligatorio");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        if (vehiculo.getAno() == null) {
            errorResponse.put("error", "El año es obligatorio");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        // Validar que el conductor exista
        if (vehiculo.getConductor() == null || vehiculo.getConductor().getIdConductor() == null) {
            errorResponse.put("error", "El conductor es obligatorio");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        Optional<Conductor> conductorExistente = conductorService.obtenerConductorPorId(vehiculo.getConductor().getIdConductor());
        if (conductorExistente.isEmpty()) {
            errorResponse.put("error", "No existe un conductor con ID: " + vehiculo.getConductor().getIdConductor());
            return ResponseEntity.badRequest().body(errorResponse);
        }

        // Validar que no exista otro vehículo con la misma placa
        if (vehiculoService.existeVehiculoPorPlaca(vehiculo.getPlaca())) {
            errorResponse.put("error", "Ya existe un vehículo con la placa: " + vehiculo.getPlaca());
            return ResponseEntity.badRequest().body(errorResponse);
        }

        // Validar longitud de placa (6 caracteres)
        if (vehiculo.getPlaca().length() != 6) {
            errorResponse.put("error", "La placa debe tener exactamente 6 caracteres");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        Vehiculo vehiculoGuardado = vehiculoService.guardarVehiculo(vehiculo);
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculoGuardado);
    }

    @PutMapping("/{idVehiculo}")
    public ResponseEntity<?> actualizarVehiculo(@PathVariable Long idVehiculo, @RequestBody Vehiculo vehiculo) {
        Map<String, String> errorResponse = new HashMap<>();

        // Verificar que el vehículo existe
        Optional<Vehiculo> vehiculoExistente = vehiculoService.obtenerVehiculoPorId(idVehiculo);
        if (vehiculoExistente.isEmpty()) {
            errorResponse.put("error", "No existe un vehículo con ID: " + idVehiculo);
            return ResponseEntity.notFound().build();
        }

        // Validar campos obligatorios
        if (vehiculo.getPlaca() == null || vehiculo.getPlaca().trim().isEmpty()) {
            errorResponse.put("error", "La placa es obligatoria");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        // Validar que el conductor exista
        if (vehiculo.getConductor() == null || vehiculo.getConductor().getIdConductor() == null) {
            errorResponse.put("error", "El conductor es obligatorio");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        Optional<Conductor> conductorExistente = conductorService.obtenerConductorPorId(vehiculo.getConductor().getIdConductor());
        if (conductorExistente.isEmpty()) {
            errorResponse.put("error", "No existe un conductor con ID: " + vehiculo.getConductor().getIdConductor());
            return ResponseEntity.badRequest().body(errorResponse);
        }

        // Validar que no exista otro vehículo con la misma placa (excluyendo el actual)
        Optional<Vehiculo> vehiculoConMismaPlaca = vehiculoService.obtenerVehiculoPorPlaca(vehiculo.getPlaca());
        if (vehiculoConMismaPlaca.isPresent() && !vehiculoConMismaPlaca.get().getIdVehiculo().equals(idVehiculo)) {
            errorResponse.put("error", "Ya existe otro vehículo con la placa: " + vehiculo.getPlaca());
            return ResponseEntity.badRequest().body(errorResponse);
        }

        // Validar longitud de placa
        if (vehiculo.getPlaca().length() != 6) {
            errorResponse.put("error", "La placa debe tener exactamente 6 caracteres");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        Vehiculo vehiculoActualizado = vehiculoService.actualizarVehiculo(idVehiculo, vehiculo);
        if (vehiculoActualizado != null) {
            return ResponseEntity.ok(vehiculoActualizado);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{idVehiculo}")
    public ResponseEntity<Void> eliminarVehiculo(@PathVariable Long idVehiculo) {
        Optional<Vehiculo> vehiculo = vehiculoService.obtenerVehiculoPorId(idVehiculo);
        if (vehiculo.isPresent()) {
            vehiculoService.eliminarVehiculo(idVehiculo);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}