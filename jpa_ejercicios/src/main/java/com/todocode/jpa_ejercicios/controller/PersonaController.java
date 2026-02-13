package com.todocode.jpa_ejercicios.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.todocode.jpa_ejercicios.model.Persona;
import com.todocode.jpa_ejercicios.service.PersonaService;

@RestController
public class PersonaController {

	@Autowired
	public PersonaService servicioPersona;

	@GetMapping("/personas/traer")
	public List<Persona> getPersonas() {
		return servicioPersona.getPersonas();

	}
	
	@GetMapping("/personas/traer/{id}")
	public Persona getPersona(@PathVariable Long id) {
		 Persona p = servicioPersona.findPersona(id);
		 return p;
	}

	@PostMapping("/personas/crear")
	public String crearPersona(@RequestBody Persona p) {
		servicioPersona.savePersona(p);

		return "Persona guardada";
	}

	@DeleteMapping("/personas/delete/{id}")
	public String deletePersona(@PathVariable Long id) {
		servicioPersona.deletePersona(id);
		return "Persona eliminada correctamente";
	}

	@PutMapping("/personas/editar/{id_original}")
	public Persona updatePersona(@PathVariable Long id_original,
			@RequestParam(required=false,name ="id")Long id_nueva, 
			@RequestParam(required=false,name ="nombre")String nuevoNombre, 
			@RequestParam(required=false,name ="apellido")String nuevoApellido, 
			@RequestParam(required=false,name ="edad")int nuevaEdad){ 
        servicioPersona.editarPersona(id_original, id_nueva, nuevoNombre, nuevoApellido, nuevaEdad);
        Persona p = servicioPersona.findPersona(id_nueva);
		return p;
	}
}
