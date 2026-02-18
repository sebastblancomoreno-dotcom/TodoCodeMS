package com.ejerciciojpa2.clinicaveterinaria.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@JsonPropertyOrder({
    "nombreMascota",
    "especie",
    "raza",
    "nombreDuenio",
    "apellidoDuenio"})
public class MascotaDuenioDTO {
	String nombreDuenio;
	String apellidoDuenio;
	String nombreMascota;
	String especie;
	String raza;
	
	
}
