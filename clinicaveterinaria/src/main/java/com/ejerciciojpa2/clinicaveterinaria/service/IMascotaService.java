package com.ejerciciojpa2.clinicaveterinaria.service;

import org.springframework.http.ResponseEntity;

public interface IMascotaService {
	public String crearMascota(String nombreMascota, String especie, String raza, String color,Integer idDuenio);
	public ResponseEntity<?> traerMascota(Integer idMascota);
//	public Optional<Duenio> buscarPorDni(String Dni);
//	public Duenio actualizar(Integer id,String nombre,String apellido,Integer telefono,String dniNuevo);
//	public String borrar(Integer idDuenio);
}
