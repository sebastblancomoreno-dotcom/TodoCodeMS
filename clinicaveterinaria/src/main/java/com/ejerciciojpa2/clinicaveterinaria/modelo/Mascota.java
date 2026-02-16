package com.ejerciciojpa2.clinicaveterinaria.modelo;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Mascota {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idMascota;
	private String nombreMascota;
	private String especie;
	private String raza;
	private String color;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_Duenio_FK", referencedColumnName = "idDuenio")
	@JsonBackReference
	private Duenio duenio;

	public Mascota() {
	};

	public Mascota(Integer idMascota, String nombreMascota, String especie, String raza, String color) {

		this.idMascota = idMascota;
		this.nombreMascota = nombreMascota;
		this.especie = especie;
		this.raza = raza;
		this.color = color;
	}

	@Override
	public int hashCode() {
		return Objects.hash(idMascota);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Mascota other = (Mascota) obj;
		return Objects.equals(idMascota, other.idMascota);
	}

}
