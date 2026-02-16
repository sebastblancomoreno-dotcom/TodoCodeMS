package com.ejerciciojpa2.clinicaveterinaria.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ejerciciojpa2.clinicaveterinaria.service.IMascotaService;

@RestController
public class MascotaController {


	@Autowired
	IMascotaService servMascota;

  

	@PostMapping("/crearMascota")
	public String crearMascota(
			
			@RequestParam String nombreMascota,
			@RequestParam String especie, 
			@RequestParam String raza, 
			@RequestParam String color,
			@RequestParam Integer idDuenio) {

		return servMascota.crearMascota(nombreMascota, especie, raza, color, idDuenio);
	}
	
	@GetMapping("/mascota")
	public ResponseEntity<?> traerMascota(@RequestParam Integer idMascota) {
		
		return servMascota.traerMascota(idMascota);
				
				
	}
}
