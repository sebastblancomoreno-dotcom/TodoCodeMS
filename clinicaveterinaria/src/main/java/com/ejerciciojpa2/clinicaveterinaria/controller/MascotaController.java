package com.ejerciciojpa2.clinicaveterinaria.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ejerciciojpa2.clinicaveterinaria.modelo.Mascota;
import com.ejerciciojpa2.clinicaveterinaria.service.IMascotaService;


@RestController
public class MascotaController {

	@Autowired
	IMascotaService servMascota;

	@PostMapping("/crearMascota")
	public String crearMascota(

			@RequestParam String nombreMascota, @RequestParam String especie, @RequestParam String raza,
			@RequestParam String color, @RequestParam Integer idDuenio) {

		return servMascota.crearMascota(nombreMascota, especie, raza, color, idDuenio);
	}

	@GetMapping("/mascota")
	public ResponseEntity<?> traerMascota(@RequestParam Integer idMascota) {

		return servMascota.traerMascota(idMascota);

	}

	@GetMapping("/mascotas")
	public List<Mascota> traerMascota() {

		return servMascota.traerMascotas();

	}

	@PatchMapping("/actualizar")
	public ResponseEntity<?> actualizarMascota(@RequestParam Integer idMascota,
			@RequestParam(required = false) String nombreMascota, @RequestParam(required = false) String especie,
			@RequestParam(required = false) String raza, @RequestParam(required = false) String color,
			@RequestParam(required = false) Integer idDuenio) {
		return servMascota.actualizarMascota(idMascota, nombreMascota, especie, raza, color, idDuenio);
	}
	@DeleteMapping("/deleteMascota")
	public ResponseEntity<?> borrar(@RequestParam Integer idMascota){
		return servMascota.borrar(idMascota);
	}
	@GetMapping("/caniche")
	public ResponseEntity<?> traerRaza(@RequestParam String raza, @RequestParam String especie){
		List<Mascota> mascotas = servMascota.traerRaza(raza, especie);
		if(mascotas.isEmpty()){
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body("No se ha encontrado mascotas con esa caracteristica.");}
	
		return ResponseEntity.ok(mascotas);
	}
}
