package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.model.Cita;

import java.time.LocalDate;
import java.time.LocalTime;

public interface CitaRepository extends JpaRepository<Cita, Long> {
    boolean existsByDoctorIdAndFechaAndHoraAndActivoTrue(Long doctorId, LocalDate fecha, LocalTime hora);
}
