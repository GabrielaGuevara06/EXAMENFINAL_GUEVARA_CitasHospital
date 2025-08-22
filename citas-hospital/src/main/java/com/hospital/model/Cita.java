package com.hospital.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Cita {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  private Paciente paciente;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  private Doctor doctor;

  @NotNull
  private LocalDate fecha;

  @NotNull
  private LocalTime hora;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private EstadoCita estado;

  @Size(max = 500)
  private String notas;

  @Column(nullable = false)
  private Boolean activo = true;

  protected Cita() {}

  // --------- BUILDER ----------
  private Cita(Builder b) {
    this.paciente = b.paciente;
    this.doctor = b.doctor;
    this.fecha = b.fecha;
    this.hora = b.hora;
    this.estado = b.estado;
    this.notas = b.notas;
    this.activo = b.activo;
  }

  public static class Builder {
    private Paciente paciente;
    private Doctor doctor;
    private LocalDate fecha;
    private LocalTime hora;
    private EstadoCita estado = EstadoCita.PROGRAMADA;
    private String notas;
    private Boolean activo = true;

    public Builder paciente(Paciente p){ this.paciente=p; return this; }
    public Builder doctor(Doctor d){ this.doctor=d; return this; }
    public Builder fecha(LocalDate f){ this.fecha=f; return this; }
    public Builder hora(LocalTime h){ this.hora=h; return this; }
    public Builder estado(EstadoCita e){ this.estado=e; return this; }
    public Builder notas(String n){ this.notas=n; return this; }
    public Builder activo(Boolean a){ this.activo=a; return this; }

    public Cita build() {
      if (paciente == null || doctor == null)
        throw new IllegalArgumentException("Paciente y Doctor son obligatorios");
      if (fecha == null || hora == null)
        throw new IllegalArgumentException("Fecha y hora son obligatorios");
      if (fecha.isBefore(LocalDate.now()))
        throw new IllegalArgumentException("La fecha no puede ser pasada");
      return new Cita(this);
    }
  }

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public Paciente getPaciente() {
	return paciente;
}

public void setPaciente(Paciente paciente) {
	this.paciente = paciente;
}

public Doctor getDoctor() {
	return doctor;
}

public void setDoctor(Doctor doctor) {
	this.doctor = doctor;
}

public LocalDate getFecha() {
	return fecha;
}

public void setFecha(LocalDate fecha) {
	this.fecha = fecha;
}

public LocalTime getHora() {
	return hora;
}

public void setHora(LocalTime hora) {
	this.hora = hora;
}

public EstadoCita getEstado() {
	return estado;
}

public void setEstado(EstadoCita estado) {
	this.estado = estado;
}

public String getNotas() {
	return notas;
}

public void setNotas(String notas) {
	this.notas = notas;
}

public Boolean getActivo() {
	return activo;
}

public void setActivo(Boolean activo) {
	this.activo = activo;
}

  
  
}
