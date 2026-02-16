package com.ejerciciojpa2.clinicaveterinaria.controller;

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

import com.ejerciciojpa2.clinicaveterinaria.modelo.Duenio;
import com.ejerciciojpa2.clinicaveterinaria.service.IDuenioService;

@RestController
public class DuenioController {

	@Autowired
	IDuenioService servDuenio;

	@PostMapping("/crearDuenio")
	public String crearDuenio(@RequestParam String dni, @RequestParam String nombre, @RequestParam String apellido,
			@RequestParam(required = false) Integer telefono) throws Exception {

		return servDuenio.crearDuenio(dni, nombre, apellido, telefono);

	}

	@GetMapping("/Duenio")
	public ResponseEntity<?> consultaDuenio(@RequestParam String dni) {
		Optional<Duenio> duenioOpt = servDuenio.buscarPorDni(dni);
		if (duenioOpt.isPresent()) {
			return ResponseEntity.ok(duenioOpt.get());
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se ha encontrado dueño con DNI: " + dni);
		}
	}

	@PatchMapping("/actualizaDuenio")
	public ResponseEntity<?> actualizaDuenio(
	        @RequestParam(required = false) String nombre,
	        @RequestParam(required = false) String apellido,
	        @RequestParam(required = false) Integer telefono,
	        @RequestParam(required = false) String dniNuevo,
	        @RequestParam String dniOld) {

	    Optional<Duenio> duenioOpt = servDuenio.buscarPorDni(dniOld);

	    if (duenioOpt.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body("No se ha encontrado dueño con DNI: " + dniOld);
	    }

	    // Verificar que al menos un campo venga para actualizar
	    if (nombre == null && apellido == null && telefono == null && dniNuevo == null) {
	        return ResponseEntity.badRequest()
	                .body("Debe enviar al menos un campo para actualizar");
	    }
	    
	    try {
	        Duenio duenio = duenioOpt.get();

	        duenio = servDuenio.actualizar(
	                duenio.getIdDuenio(),
	                nombre,
	                apellido,
	                telefono,
	                dniNuevo
	        );

	        return ResponseEntity.ok(duenio);

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Error al actualizar dueño: " + e.getMessage());
	    }
	    
	}
	@DeleteMapping("/delete/")
	public String borrar(@RequestParam Integer idDuenio){
		return servDuenio.borrar(idDuenio);
	}
	
}