package com.ejerciciojpa2.clinicaveterinaria.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.ejerciciojpa2.clinicaveterinaria.modelo.Mascota;

public interface IMascotaService {
	public String crearMascota(String nombreMascota, String especie, String raza, String color,Integer idDuenio);
	public ResponseEntity<?> traerMascota(Integer idMascota);
	public List<Mascota> traerMascotas();
	public ResponseEntity<?> actualizarMascota(Integer idMascota, String nombre,String especie, String raza,String color,Integer idDuenio);
	public ResponseEntity<?>  borrar(Integer id);
	public List<Mascota> traerRaza(String raza,String especie);
//	public Optional<Duenio> buscarPorDni(String Dni);
//	public Duenio actualizar(Integer id,String nombre,String apellido,Integer telefono,String dniNuevo);
//	public String borrar(Integer idDuenio);
}
