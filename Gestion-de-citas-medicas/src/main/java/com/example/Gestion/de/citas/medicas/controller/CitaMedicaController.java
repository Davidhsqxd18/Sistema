package com.example.Gestion.de.citas.medicas.controller;

import com.example.Gestion.de.citas.medicas.dto.CitaMedicaDTO;
import com.example.Gestion.de.citas.medicas.entity.CitaMedica;
import com.example.Gestion.de.citas.medicas.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/citas")
public class CitaMedicaController {

    @Autowired
    private CitaMedicaService service;

    @GetMapping
    public List<CitaMedica> listar() {
        return service.listar();
    }

    @PostMapping
    public CitaMedica guardar(@RequestBody CitaMedicaDTO dto) {
        return service.guardar(dto);
    }

    @PutMapping("/{id}")
    public CitaMedica actualizar(@PathVariable String id, @RequestBody CitaMedicaDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        service.eliminar(id);
    }

    // Buscar citas por ID del paciente
    @GetMapping("/paciente/{idPaciente}")
    public List<CitaMedica> citasPorPaciente(@PathVariable Long idPaciente) {
        return service.citasPorPaciente(idPaciente);
    }

    // Buscar citas por ID del doctor
    @GetMapping("/doctor/{idDoctor}")
    public List<CitaMedica> citasPorDoctor(@PathVariable Long idDoctor) {
        return service.citasPorDoctor(idDoctor);
    }
}
