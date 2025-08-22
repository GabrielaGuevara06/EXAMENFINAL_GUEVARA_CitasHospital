package com.hospital.service;
import java.util.List;

import com.hospital.model.Paciente;

public interface PacienteService {
  Paciente crear(Paciente p);
  List<Paciente> listar();
  Paciente obtener(Long id);
  Paciente actualizar(Long id, Paciente p);
  void eliminar(Long id);
}
