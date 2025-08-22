package com.hospital.dto;

public class CitaResponse {
  private Long id;
  private Long pacienteId;
  private Long doctorId;
  private String fecha;
  private String hora;
  private String estado;
  private String notas;
  private Boolean activo;
public CitaResponse(Long id, Long pacienteId, Long doctorId, String fecha, String hora, String estado, String notas,
		Boolean activo) {
	
	super();
	this.id = id;
	this.pacienteId = pacienteId;
	this.doctorId = doctorId;
	this.fecha = fecha;
	this.hora = hora;
	this.estado = estado;
	this.notas = notas;
	this.activo = activo;
}
public CitaResponse() {
}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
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
