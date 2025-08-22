package com.hospital.service;

import com.hospital.exception.*;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.hospital.exception.BadRequestException;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.model.Paciente;
import com.hospital.repository.PacienteRepository;

import java.util.List;

@Service
public class PacienteServiceImpl implements PacienteService {

  private final PacienteRepository repo;
  public PacienteServiceImpl(PacienteRepository repo){ this.repo = repo; }

  @Override
  public Paciente crear(Paciente p) {
    if (repo.existsByDni(p.getDni()))
      throw new BadRequestException("DNI ya registrado");
    try {
      return repo.save(p);
    } catch (DataIntegrityViolationException e) {
      throw new BadRequestException("Violación de integridad: " + e.getMostSpecificCause().getMessage());
    } catch (Exception e) {
      throw new RuntimeException("No se pudo crear el paciente");
    }
  }

  @Override public List<Paciente> listar(){ return repo.findAll(); }

  @Override
  public Paciente obtener(Long id){
    return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado"));
  }

  @Override
  public Paciente actualizar(Long id, Paciente p){
    Paciente db = obtener(id);
    db.setNombre(p.getNombre());
    db.setDni(p.getDni());
    db.setFechaNacimiento(p.getFechaNacimiento());
    db.setTelefono(p.getTelefono());
    db.setCorreo(p.getCorreo());
    db.setActivo(p.getActivo());
    return repo.save(db);
  }

  @Override
  public void eliminar(Long id){
    Paciente db = obtener(id);
    repo.delete(db);
  }
}
