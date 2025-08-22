package com.hospital.service;

import java.util.List;

import com.hospital.dto.CitaRequest;
import com.hospital.dto.CitaResponse;

public interface CitaService {
  CitaResponse crear(CitaRequest req);
  List<CitaResponse> listar();
  CitaResponse obtener(Long id);
  CitaResponse actualizar(Long id, CitaRequest req);
  void eliminar(Long id);
}
