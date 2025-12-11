package com.example.Gestion.de.citas.medicas.controller;

import com.example.Gestion.de.citas.medicas.dto.DoctorDTO;
import com.example.Gestion.de.citas.medicas.entity.Doctor;
import com.example.Gestion.de.citas.medicas.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctores")
public class DoctorController {

    @Autowired
    private DoctorService service;

    @GetMapping
    public List<Doctor> listar() {
        return service.listar();
    }

    @PostMapping
    public Doctor guardar(@RequestBody DoctorDTO dto) {
        return service.guardar(dto);
    }

    @PutMapping("/{id}")
    public Doctor actualizar(@PathVariable Long id, @RequestBody DoctorDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
