package com.hospital.service;

import com.hospital.exception.ResourceNotFoundException;
import com.hospital.model.Doctor;
import com.hospital.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    @Autowired
    public DoctorServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public List<Doctor> obtenerTodos() {
        return doctorRepository.findAll();
    }

    @Override
    public Optional<Doctor> obtenerPorId(Long id) {
        return doctorRepository.findById(id);
    }

    @Override
    public Doctor guardar(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    @Override
    public Doctor actualizar(Long id, Doctor detalles) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor no encontrado con id: " + id));

        doctor.setNombre(detalles.getNombre());
        doctor.setEspecialidad(detalles.getEspecialidad());
        doctor.setTelefono(detalles.getTelefono());
        doctor.setCorreo(detalles.getCorreo());
        doctor.setActivo(detalles.getActivo());

        return doctorRepository.save(doctor);
    }

    @Override
    public void eliminar(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor no encontrado con id: " + id));

        doctorRepository.delete(doctor);
    }
}
