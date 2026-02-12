package com.todocode.jugadores.model;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class Jugador {
private Integer idJugador;
private String dni;
private String nombre;
private String apellido;
private Integer edad;
private Float peso;
private Float estatura;

public void Jugador() {}


public Jugador(Integer idJugador, String dni, String nombre, String apellido, Integer edad, Float peso,
		Float estatura) {
	
	this.idJugador = idJugador;
	this.dni = dni;
	this.nombre = nombre;
	this.apellido = apellido;
	this.edad = edad;
	this.peso = peso;
	this.estatura = estatura;
}


@Override
public String toString() {
	return "Jugador [idJugador=" + idJugador + ", dni=" + dni + ", nombre=" + nombre + ", apellido=" + apellido
			+ ", edad=" + edad + ", peso=" + peso + ", estatura=" + estatura + "]";
}


}
