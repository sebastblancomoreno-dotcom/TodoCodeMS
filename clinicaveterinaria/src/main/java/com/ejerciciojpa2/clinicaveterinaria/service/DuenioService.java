package com.ejerciciojpa2.clinicaveterinaria.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ejerciciojpa2.clinicaveterinaria.modelo.Duenio;
import com.ejerciciojpa2.clinicaveterinaria.repository.IDuenioRepository;

@Service
public class DuenioService implements IDuenioService {
	@Autowired
	IDuenioRepository repoDuenio;

	@Override
	public String crearDuenio(String dni, String nombre, String apellido, Integer telefono) {
		Duenio duenio = new Duenio();
		duenio.setDni(dni);
		duenio.setNombreDuenio(nombre);
		if (nombre == null || nombre.isEmpty()) {
			return "Error: el nombre no puede estar vacío";
		}
		duenio.setTelefono(telefono);
		if (telefono == null) {
			return "Error: el telefono no puede estar vacío";
		}
		duenio.setApellidoDuenio(apellido);
		if (apellido == null || apellido.isEmpty()) {
			return "Error: el apellido no puede estar vacío";
		}
		try {
			repoDuenio.save(duenio);
			return "Dueño Guardado correctamente";
		} catch (Exception e) {
			e.printStackTrace();

			return e.getMessage();

		}

	}

	@Override
	public Optional buscarPorDni(String dni) {
		Optional<Duenio> duenio = repoDuenio.findByDni(dni);
		return duenio;

	}

	@Override
	public Duenio actualizar(Integer id, String nombre, String apellido, Integer telefono, String dniNuevo) {
		Optional<Duenio> duenio = repoDuenio.findById(id);
		Duenio actualizado = duenio.get();
		if (nombre != null && !nombre.isBlank())
			actualizado.setNombreDuenio(nombre);
		if (apellido != null && !apellido.isBlank())
			actualizado.setApellidoDuenio(apellido);
		if (dniNuevo != null && !dniNuevo.isBlank())
			actualizado.setDni(dniNuevo);
		if (telefono != null)
			actualizado.setTelefono(telefono);
		return repoDuenio.save(actualizado);

	}

	@Override
	public String borrar(Integer idDuenio) {
		Optional<Duenio> duenio = repoDuenio.findById(idDuenio);
		if (duenio.isPresent()) {
			repoDuenio.deleteById(idDuenio);
			return "Dueño borrado";
		} else {

			return "El Dueño no existe";
		}

	}
}
