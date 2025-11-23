package com.example.Vehiculos_seguro.controller;

import com.example.Vehiculos_seguro.entity.Vehiculo;
import com.example.Vehiculos_seguro.service.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    // GET - Obtener todos los vehículos
    @GetMapping("/list")
    public ResponseEntity<List<Vehiculo>> obtenerTodosLosVehiculos(){
        List<Vehiculo> vehiculos = vehiculoService.obtenerTodosLosVehiculos();
        return ResponseEntity.ok(vehiculos);
    }

    @GetMapping("/search/id/{idVehiculo}")
    public ResponseEntity<?> obtenerVehiculoPorId(@PathVariable Long idVehiculo) {
        Optional<Vehiculo> vehiculo = vehiculoService.obtenerVehiculoPorId(idVehiculo);

        return vehiculo.isPresent()
                ? ResponseEntity.ok(vehiculo.get())
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Vehiculo no encontrado");
    }


    // GET - Obtener vehículo por placa
    @GetMapping("/search/placa/{placa}")
    public ResponseEntity<Vehiculo> obtenerVehiculoPorPlaca(@PathVariable String placa) {
        try {
            Optional<Vehiculo> vehiculo = vehiculoService.obtenerVehiculoPorPlaca(placa);
            return vehiculo.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // POST - Crear nuevo vehículo
    @PostMapping("/register")
    public ResponseEntity<?> registerVehiculo(@RequestBody Vehiculo vehiculo){
        try {
            Vehiculo nuevoVehiculo = vehiculoService.guardarVehiculo(vehiculo);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoVehiculo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> actualizarVehiculo(@PathVariable Long id, @RequestBody Vehiculo vehiculo) {
        try {
            Vehiculo vehiculoActualizado = vehiculoService.actualizarVehiculo(id, vehiculo);
            return ResponseEntity.ok(vehiculoActualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    // DELETE - Eliminar vehículo
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> eliminarVehiculo(@PathVariable Long id) {
        try {
            vehiculoService.eliminarVehiculo(id);
            return ResponseEntity.ok().body("Vehículo eliminado correctamente");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    // GET - Verificar si existe vehículo por placa
    @GetMapping("/existe/{placa}")
    public ResponseEntity<Boolean> existeVehiculoPorPlaca(@PathVariable String placa) {
        try {
            boolean existe = vehiculoService.existeVehiculoPorPlaca(placa);
            return ResponseEntity.ok(existe);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}