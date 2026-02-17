package com.ejerciciojpa2.clinicaveterinaria.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import com.ejerciciojpa2.clinicaveterinaria.modelo.Duenio;
import com.ejerciciojpa2.clinicaveterinaria.modelo.Mascota;
import com.ejerciciojpa2.clinicaveterinaria.repository.IDuenioRepository;
import com.ejerciciojpa2.clinicaveterinaria.repository.IMascotaRepository;

@Service
public class MascotaService implements IMascotaService {

	@Autowired
	IMascotaRepository repoMascota;
	@Autowired
	IDuenioRepository repoDuenio;

	@Override
	// Crear
	public String crearMascota(String nombreMascota, String especie, String raza, String color, Integer idDuenio) {
		Optional<Duenio> duenioOpt = repoDuenio.findById(idDuenio);
		Mascota mascota = new Mascota();
		if (duenioOpt.isPresent()) {
			mascota.setDuenio(duenioOpt.get());
			mascota.setColor(color);
			mascota.setEspecie(especie);
			mascota.setNombreMascota(nombreMascota);
			mascota.setRaza(raza);
			repoMascota.save(mascota);
			return "Mascota insertada";
		} else {
			return "El dueño seleccionado no existe";
		}
	}

	// buscar una mascota
	@Override
	public ResponseEntity<?> traerMascota(Integer idMascota) {
		Optional<Mascota> mascotaOpt = repoMascota.findById(idMascota);
		Mascota mascota;
		if (mascotaOpt.isPresent()) {
			return ResponseEntity.ok(mascotaOpt.get());
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se ha encontrado mascota con ID: " + idMascota);
		}
	}

	// buscar todas
	@Override
	public List<Mascota> traerMascotas() {
		List<Mascota> mascotas = repoMascota.findAll();
		return mascotas;
	}

	// actualizar
	@Override
	public ResponseEntity<?> actualizarMascota(Integer idMascota, String nombre, String especie, String raza,
			String color, Integer idDuenio) {
		Optional<Mascota> mascotaOpt = repoMascota.findById(idMascota);
		if (mascotaOpt.isPresent()) {
			Mascota mascota = mascotaOpt.get();
			if (idDuenio != null) {
				Optional<Duenio> duenioOpt = repoDuenio.findById(idDuenio);
				if (duenioOpt.isEmpty()) {
					return ResponseEntity.status(HttpStatus.NOT_FOUND)
							.body("No se ha encontrado dueño con ID: " + idDuenio);
				}
				mascota.setDuenio(duenioOpt.get());

			}
			if (color != null && !color.isBlank())
				mascota.setColor(color);

			if (especie != null && !especie.isBlank())
				mascota.setEspecie(especie);

			if (raza != null && !raza.isBlank())
				mascota.setRaza(raza);

			if (nombre != null && !nombre.isBlank())
				mascota.setNombreMascota(nombre);

			return ResponseEntity.ok(repoMascota.save(mascotaOpt.get()));

		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se ha encontrado mascota con ID: " + idMascota);
		}
	}

	@Override
	public ResponseEntity<?> borrar(@RequestParam Integer idMascota) {
		Optional<Mascota> mascota = repoMascota.findById(idMascota);

		if (mascota.isPresent()) {
			repoMascota.deleteById(idMascota);
			return ResponseEntity.ok("Mascota borrada");
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Mascota no encontrada");
		}
	}
	@Override
	public List<Mascota> traerRaza(String raza,String especie){
		List<Mascota> mascotas= repoMascota.findByRazaAndEspecie(raza,especie);
		return mascotas;
	}
}
