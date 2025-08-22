package com.hospital.service;

import com.hospital.dto.*;
import com.hospital.exception.*;
import com.hospital.model.*;
import com.hospital.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hospital.dto.CitaRequest;
import com.hospital.dto.CitaResponse;
import com.hospital.exception.BadRequestException;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.model.Cita;
import com.hospital.model.Doctor;
import com.hospital.model.EstadoCita;
import com.hospital.model.Paciente;
import com.hospital.repository.CitaRepository;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.PacienteRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CitaServiceImpl implements CitaService {

  private final CitaRepository citaRepo;
  private final PacienteRepository pacRepo;
  private final DoctorRepository docRepo;

  public CitaServiceImpl(CitaRepository c, PacienteRepository p, DoctorRepository d) {
    this.citaRepo = c; this.pacRepo = p; this.docRepo = d;
  }

  private CitaResponse map(Cita c){
    CitaResponse r = new CitaResponse();
    r.setId(c.getId());
    r.setPacienteId(c.getPaciente().getId());
    r.setDoctorId(c.getDoctor().getId());
    r.setFecha(c.getFecha().toString());
    r.setHora(c.getHora().toString());
    r.setEstado(c.getEstado().name());
    r.setNotas(c.getNotas());
    r.setActivo(c.getActivo());
    return r;
  }

  @Override @Transactional
  public CitaResponse crear(CitaRequest req) {
    Paciente p = pacRepo.findById(req.getPacienteId())
      .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado"));
    Doctor d = docRepo.findById(req.getDoctorId())
      .orElseThrow(() -> new ResourceNotFoundException("Doctor no encontrado"));

    LocalDate fecha = LocalDate.parse(req.getFecha());
    LocalTime hora = LocalTime.parse(req.getHora());

    if (citaRepo.existsByDoctorIdAndFechaAndHoraAndActivoTrue(d.getId(), fecha, hora))
      throw new BadRequestException("Conflicto: el doctor ya tiene una cita en ese horario");

    Cita cita = new Cita.Builder()
        .paciente(p).doctor(d)
        .fecha(fecha).hora(hora)
        .estado(EstadoCita.valueOf(req.getEstado()))
        .notas(req.getNotas())
        .activo(req.getActivo() != null ? req.getActivo() : true)
        .build();

    cita = citaRepo.save(cita);
    return map(cita);
  }

  @Override
  public List<CitaResponse> listar(){
    return citaRepo.findAll().stream().map(this::map).collect(Collectors.toList());
  }

  @Override
  public CitaResponse obtener(Long id){
    Cita c = citaRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada"));
    return map(c);
  }

  @Override @Transactional
  public CitaResponse actualizar(Long id, CitaRequest req){
    Cita c = citaRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada"));
    Paciente p = pacRepo.findById(req.getPacienteId())
      .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado"));
    Doctor d = docRepo.findById(req.getDoctorId())
      .orElseThrow(() -> new ResourceNotFoundException("Doctor no encontrado"));

    LocalDate fecha = LocalDate.parse(req.getFecha());
    LocalTime hora = LocalTime.parse(req.getHora());

    // Evitar marcar conflicto con la misma cita si no cambia el horario
    if (!(d.getId().equals(c.getDoctor().getId()) && fecha.equals(c.getFecha()) && hora.equals(c.getHora()))) {
      if (citaRepo.existsByDoctorIdAndFechaAndHoraAndActivoTrue(d.getId(), fecha, hora))
        throw new BadRequestException("Conflicto: el doctor ya tiene una cita en ese horario");
    }

    c.setPaciente(p);
    c.setDoctor(d);
    c.setFecha(fecha);
    c.setHora(hora);
    c.setEstado(EstadoCita.valueOf(req.getEstado()));
    c.setNotas(req.getNotas());
    c.setActivo(req.getActivo() != null ? req.getActivo() : c.getActivo());

    return map(citaRepo.save(c));
  }

  @Override
  public void eliminar(Long id){
    Cita c = citaRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cita no encontrada"));
    citaRepo.delete(c);
  }
}
