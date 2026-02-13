package com.todocode.jpa_ejercicios.service;

import java.util.List;

import com.todocode.jpa_ejercicios.model.Persona;

public interface IPersonaService {
//metodo traer persona
//lectura
	public List<Persona> getPersonas();
//alta 
	public void savePersona(Persona perso);
//baja
public void deletePersona(Long id);
//lectura un solo registro
public Persona findPersona(Long id);
//edicion modificacion
public void editarPersona(Long idOriginal,Long idNueva,String nuevoNombre,String nuevoApellido,int nuevaEdad);
}