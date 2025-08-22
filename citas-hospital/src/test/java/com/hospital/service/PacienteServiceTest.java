package com.hospital.service;

import com.hospital.exception.BadRequestException;
import com.hospital.model.Paciente;
import com.hospital.repository.PacienteRepository;
import com.hospital.service.PacienteServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PacienteServiceTest {

  @Test
  void noPermitirDniDuplicado() {
    PacienteRepository repo = Mockito.mock(PacienteRepository.class);
    PacienteServiceImpl service = new PacienteServiceImpl(repo);

    Paciente p = new Paciente();
    p.setNombre("Ana");
    p.setDni("12345678");
    p.setFechaNacimiento(LocalDate.of(1999,5,10));
    when(repo.existsByDni("12345678")).thenReturn(true);

    assertThrows(BadRequestException.class, () -> service.crear(p));
    verify(repo, times(1)).existsByDni("12345678");
  }
}
