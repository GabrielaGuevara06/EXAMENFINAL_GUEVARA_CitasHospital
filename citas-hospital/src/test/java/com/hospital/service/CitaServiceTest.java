package com.hospital.service;

import com.hospital.model.*;
import com.hospital.repository.*;

import org.junit.jupiter.api.Test;

import com.hospital.dto.CitaRequest;
import com.hospital.exception.BadRequestException;
import com.hospital.model.Doctor;
import com.hospital.model.Paciente;
import com.hospital.repository.CitaRepository;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.PacienteRepository;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CitaServiceTest {

  @Test
  void detectarConflictoDeHorario() {
    CitaRepository citaRepo = mock(CitaRepository.class);
    PacienteRepository pacRepo = mock(PacienteRepository.class);
    DoctorRepository docRepo = mock(DoctorRepository.class);

    CitaServiceImpl service = new CitaServiceImpl(citaRepo, pacRepo, docRepo);

    Paciente pac = new Paciente(); pac.setId(1L);
    Doctor doc = new Doctor(); doc.setId(1L);

    when(pacRepo.findById(1L)).thenReturn(Optional.of(pac));
    when(docRepo.findById(1L)).thenReturn(Optional.of(doc));
    when(citaRepo.existsByDoctorIdAndFechaAndHoraAndActivoTrue(eq(1L), any(), any())).thenReturn(true);

    CitaRequest req = new CitaRequest();
    req.setPacienteId(1L);
    req.setDoctorId(1L);
    req.setFecha(LocalDate.now().plusDays(1).toString());
    req.setHora("09:00:00");
    req.setEstado("PROGRAMADA");

    assertThrows(BadRequestException.class, () -> service.crear(req));
  }
}
