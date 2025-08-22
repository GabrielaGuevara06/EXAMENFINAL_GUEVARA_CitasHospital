package com.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hospital.exception.ResourceNotFoundException;
import com.hospital.model.Doctor;
import com.hospital.service.DoctorService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/doctores")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    // Listar todos los doctores
    @GetMapping
    public List<Doctor> listarDoctores() {
        return doctorService.obtenerTodos();
    }

    // Buscar doctor por ID
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> obtenerDoctor(@PathVariable("id") Long id) {
        Doctor doctor = doctorService.obtenerPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor no encontrado con id: " + id));
        return ResponseEntity.ok(doctor);
    }

    // Registrar nuevo doctor
    @PostMapping
    public ResponseEntity<Doctor> crearDoctor(@Valid @RequestBody Doctor doctor) {
        return ResponseEntity.ok(doctorService.guardar(doctor));
    }

    // Actualizar doctor
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> actualizarDoctor(@PathVariable("id") Long id, @Valid @RequestBody Doctor doctorDetalles) {
        Doctor actualizado = doctorService.actualizar(id, doctorDetalles);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar doctor
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDoctor(@PathVariable("id") Long id) {
        doctorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
