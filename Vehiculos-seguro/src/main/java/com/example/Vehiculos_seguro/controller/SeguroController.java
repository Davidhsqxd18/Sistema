package com.example.Vehiculos_seguro.controller;

import com.example.Vehiculos_seguro.entity.Seguro;
import com.example.Vehiculos_seguro.service.SeguroService;
import com.example.Vehiculos_seguro.service.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/seguros")
public class SeguroController {

    @Autowired
    private SeguroService seguroService;

    @Autowired
    private VehiculoService vehiculoService;

    @GetMapping
    public ResponseEntity<List<Seguro>> obtenerTodosLosSeguros() {
        List<Seguro> seguros = seguroService.obtenerTodosLosSeguros();
        return ResponseEntity.ok(seguros);
    }

    @GetMapping("/{idSeguro}")
    public ResponseEntity<Seguro> obtenerSeguroPorId(@PathVariable String idSeguro) {
        Optional<Seguro> seguro = seguroService.obtenerSeguroPorId(idSeguro);
        return seguro.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/vehiculo/{idVehiculo}")
    public ResponseEntity<List<Seguro>> obtenerSegurosPorVehiculo(@PathVariable Long idVehiculo) {
        // Verificar que el vehículo existe
        if (!vehiculoService.obtenerVehiculoPorId(idVehiculo).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        List<Seguro> seguros = seguroService.obtenerSegurosPorVehiculo(idVehiculo);
        return ResponseEntity.ok(seguros);
    }

    @PostMapping
    public ResponseEntity<Seguro> guardarSeguro(@RequestBody Seguro seguro) {
        // Verificar que el vehículo existe
        if (seguro.getVehiculo() == null || seguro.getVehiculo().getIdVehiculo() == null) {
            return ResponseEntity.badRequest().body(null);
        }

        if (!vehiculoService.obtenerVehiculoPorId(seguro.getVehiculo().getIdVehiculo()).isPresent()) {
            return ResponseEntity.badRequest().body(null);
        }

        // Verificar que no existe un seguro con el mismo número de póliza
        if (seguroService.existeSeguroPorNumeroPoliza(seguro.getNumeroPoliza())) {
            return ResponseEntity.badRequest().body(null);
        }

        Seguro seguroGuardado = seguroService.guardarSeguro(seguro);
        return ResponseEntity.status(HttpStatus.CREATED).body(seguroGuardado);
    }

    @PutMapping("/{idSeguro}")
    public ResponseEntity<Seguro> actualizarSeguro(@PathVariable String idSeguro, @RequestBody Seguro seguro) {
        Seguro seguroActualizado = seguroService.actualizarSeguro(idSeguro, seguro);
        if (seguroActualizado != null) {
            return ResponseEntity.ok(seguroActualizado);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{idSeguro}")
    public ResponseEntity<Void> eliminarSeguro(@PathVariable String idSeguro) {
        Optional<Seguro> seguro = seguroService.obtenerSeguroPorId(idSeguro);
        if (seguro.isPresent()) {
            seguroService.eliminarSeguro(idSeguro);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}