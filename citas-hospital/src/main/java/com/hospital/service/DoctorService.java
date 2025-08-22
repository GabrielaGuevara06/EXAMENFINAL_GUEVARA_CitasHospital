package com.hospital.service;

import com.hospital.model.Doctor;

import java.util.List;
import java.util.Optional;

public interface DoctorService {
    List<Doctor> obtenerTodos();
    Optional<Doctor> obtenerPorId(Long id);
    Doctor guardar(Doctor doctor);
    Doctor actualizar(Long id, Doctor detalles);
    void eliminar(Long id);
}
