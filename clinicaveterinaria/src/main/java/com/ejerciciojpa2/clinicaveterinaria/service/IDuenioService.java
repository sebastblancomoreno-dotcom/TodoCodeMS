package com.ejerciciojpa2.clinicaveterinaria.service;

import java.util.Optional;

import com.ejerciciojpa2.clinicaveterinaria.modelo.Duenio;

public interface IDuenioService{
    
	public String crearDuenio(String dni,String nombre,String apellido,Integer telefono);
	public Optional<Duenio> buscarPorDni(String Dni);
	public Duenio actualizar(Integer id,String nombre,String apellido,Integer telefono,String dniNuevo);
	public String borrar(Integer idDuenio);
}
