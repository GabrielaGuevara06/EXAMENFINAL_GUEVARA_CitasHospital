package com.hospital.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
public class Paciente {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank @Size(max = 120)
  private String nombre;

  @Pattern(regexp="\\d{8}", message="DNI debe tener 8 dígitos")
  @Column(unique = true, nullable = false, length = 8)
  private String dni;

  @Past(message="La fecha de nacimiento debe ser pasada")
  @Column(name="fecha_nacimiento", nullable = false)
  private LocalDate fechaNacimiento;

  @Size(max = 15)
  private String telefono;

  @Email @Size(max = 120)
  private String correo;

  @Column(nullable = false)
  private Boolean activo = true;

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getNombre() {
	return nombre;
}

public void setNombre(String nombre) {
	this.nombre = nombre;
}

public String getDni() {
	return dni;
}

public void setDni(String dni) {
	this.dni = dni;
}

public LocalDate getFechaNacimiento() {
	return fechaNacimiento;
}

public void setFechaNacimiento(LocalDate fechaNacimiento) {
	this.fechaNacimiento = fechaNacimiento;
}

public String getTelefono() {
	return telefono;
}

public void setTelefono(String telefono) {
	this.telefono = telefono;
}

public String getCorreo() {
	return correo;
}

public void setCorreo(String correo) {
	this.correo = correo;
}

public Boolean getActivo() {
	return activo;
}

public void setActivo(Boolean activo) {
	this.activo = activo;
}
  
  
  

  
  
  
}

