package com.hospital.controller;

import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.CitaRequest;
import com.hospital.dto.CitaResponse;
import com.hospital.service.CitaService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/citas")
public class CitaController {

  private final CitaService service;
  public CitaController(CitaService s){ this.service = s; }

  @PostMapping
  public ResponseEntity<CitaResponse> crear(@Valid @RequestBody CitaRequest req){
    return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(req));
  }

  @GetMapping
  public List<CitaResponse> listar(){ 
    return service.listar(); 
  }

  @GetMapping("/{id}")
  public CitaResponse obtener(@PathVariable("id") Long id){ 
    return service.obtener(id); 
  }

  @PutMapping("/{id}")
  public CitaResponse actualizar(@PathVariable("id") Long id, @Valid @RequestBody CitaRequest req){
    return service.actualizar(id, req);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminar(@PathVariable("id") Long id){
    service.eliminar(id);
    return ResponseEntity.noContent().build();
  }
}
