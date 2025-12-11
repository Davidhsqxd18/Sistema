package com.example.Gestion.de.citas.medicas.controller;

import com.example.Gestion.de.citas.medicas.entity.Especialidad;
import com.example.Gestion.de.citas.medicas.service.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/especialidades")
public class EspecialidadController {

    @Autowired
    private EspecialidadService service;

    @GetMapping
    public List<Especialidad> listar(@RequestParam(required = false) Integer limit) {
        if (limit != null) {
            return service.listarConLimite(limit);
        }
        return service.listar();
    }

    @PostMapping
    public Especialidad guardar(@RequestBody Especialidad esp) {
        return service.guardar(esp);
    }

    @PutMapping("/{id}")
    public Especialidad actualizar(@PathVariable String id, @RequestBody Especialidad esp) {
        return service.actualizar(id, esp);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        service.eliminar(id);
    }
}
