package com.hospital.controller;

import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.hospital.model.Paciente;
import com.hospital.service.PacienteService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pacientes")
public class PacienteController {

  private final PacienteService service;

  public PacienteController(PacienteService s){ 
      this.service = s; 
  }

  @PostMapping
  public ResponseEntity<Paciente> crear(@Valid @RequestBody Paciente p){
    return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(p));
  }

  @GetMapping
  public List<Paciente> listar(){ 
      return service.listar(); 
  }

  @GetMapping("/{id}")
  public Paciente obtener(@PathVariable("id") Long id){ 
      return service.obtener(id); 
  }

  @PutMapping("/{id}")
  public Paciente actualizar(@PathVariable("id") Long id, @Valid @RequestBody Paciente p){
      return service.actualizar(id, p);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminar(@PathVariable("id") Long id){
      service.eliminar(id);
      return ResponseEntity.noContent().build();
  }
}

