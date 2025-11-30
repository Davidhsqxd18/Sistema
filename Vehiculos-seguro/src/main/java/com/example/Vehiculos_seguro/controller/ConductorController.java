package com.example.Vehiculos_seguro.controller;

import com.example.Vehiculos_seguro.entity.Conductor;
import com.example.Vehiculos_seguro.service.ConductorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/conductores")
public class ConductorController {

    @Autowired
    private ConductorService conductorService;

    @GetMapping
    public ResponseEntity<List<Conductor>> obtenerTodosLosConductores() {
        List<Conductor> conductores = conductorService.obtenerTodosLosConductores();
        return ResponseEntity.ok(conductores);
    }
    @GetMapping("/{idConductor}")
    public ResponseEntity<Conductor> obtenerConductorPorId(@PathVariable Long idConductor) {
        Optional<Conductor> conductor = conductorService.obtenerConductorPorId(idConductor);
        return conductor.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/licencia/{licencia}")
    public ResponseEntity<Conductor> obtenerConductorPorLicencia(@PathVariable String licencia) {
        Optional<Conductor> conductor = conductorService.obtenerConductorPorLicencia(licencia);
        return conductor.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Conductor> guardarConductor(@RequestBody Conductor conductor) {
        if (conductorService.existeConductorPorLicencia(conductor.getLicencia())) {
            return ResponseEntity.badRequest().build();
        }
        Conductor conductorGuardado = conductorService.guardarConductor(conductor);
        return ResponseEntity.status(HttpStatus.CREATED).body(conductorGuardado);
    }

    @PutMapping("/{idConductor}")
    public ResponseEntity<Conductor> actualizarConductor(@PathVariable Long idConductor, @RequestBody Conductor conductor) {
        Conductor conductorActualizado = conductorService.actualizarConductor(idConductor, conductor);
        if (conductorActualizado != null) {
            return ResponseEntity.ok(conductorActualizado);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{idConductor}")
    public ResponseEntity<Void> eliminarConductor(@PathVariable Long idConductor) {
        Optional<Conductor> conductor = conductorService.obtenerConductorPorId(idConductor);
        if (conductor.isPresent()) {
            conductorService.eliminarConductor(idConductor);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}