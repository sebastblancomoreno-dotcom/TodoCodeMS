package com.ejerciciojpa2.clinicaveterinaria.modelo;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Entity
public class Duenio {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
 private Integer idDuenio;

@Column(unique = true,nullable = false)
private String dni;


 private String nombreDuenio;

 private String ApellidoDuenio;

 private Integer telefono;
 
 @OneToMany(mappedBy = "duenio")
 @JsonManagedReference
 private List<Mascota>mascotas;
 
 public Duenio() {}

 public Duenio(Integer idDuenio, String nombreDuenio, String apellidoDuenio, Integer telefono) {
	
	this.idDuenio = idDuenio;
	this.nombreDuenio = nombreDuenio;
	this.ApellidoDuenio = apellidoDuenio;
	this.telefono = telefono;
 }

 @Override
 public int hashCode() {
	return Objects.hash(idDuenio);
 }

 @Override
 public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Duenio other = (Duenio) obj;
	return Objects.equals(idDuenio, other.idDuenio);
 };
 






 
 
 
}
