package com.hospital.dto;

import jakarta.validation.constraints.*;
public class CitaRequest {
  @NotNull private Long pacienteId;
  @NotNull private Long doctorId;
  @NotBlank private String fecha; // "YYYY-MM-DD"
  @NotBlank private String hora;  // "HH:mm:ss"
  @NotBlank private String estado;
  private String notas;
  private Boolean activo = true;
public Long getPacienteId() {
	return pacienteId;
}
public void setPacienteId(Long pacienteId) {
	this.pacienteId = pacienteId;
}
public Long getDoctorId() {
	return doctorId;
}
public void setDoctorId(Long doctorId) {
	this.doctorId = doctorId;
}
public String getFecha() {
	return fecha;
}
public void setFecha(String fecha) {
	this.fecha = fecha;
}
public String getHora() {
	return hora;
}
public void setHora(String hora) {
	this.hora = hora;
}
public String getEstado() {
	return estado;
}
public void setEstado(String estado) {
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
