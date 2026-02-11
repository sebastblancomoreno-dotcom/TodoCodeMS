package com.ejercicios.todocodespring.helloworld.clases;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Platos {
	private Integer idPlato;
	private String nombre;
	private Double Precio;
	private String descripcion;

	public Platos(Integer idPlato, String nombre, Double precio, String descricion) {

		this.idPlato = idPlato;
		this.nombre = nombre;
		Precio = precio;
		this.descripcion = descricion;
	}

	public Platos() {
		// TODO Auto-generated constructor stub
	}

	public Platos devuelvePlato(Integer idPlato) {
		final List<Platos> menu = new ArrayList<Platos>();

		menu.add(new Platos(1, "Ensalada César", 8.50, "Ensalada con pollo, queso y salsa César"));
		menu.add(new Platos(2, "Sopa de verduras", 6.50, "Sopa casera con verduras de temporada"));
		menu.add(new Platos(3, "Pollo a la plancha", 11.00, "Pechuga de pollo con guarnición"));
		menu.add(new Platos(4, "Pasta carbonara", 10.50, "Pasta con salsa carbonara tradicional"));
		menu.add(new Platos(5, "Tarta de chocolate", 5.60, "Postre casero de chocolate"));
		
		Platos resultado= menu.get(idPlato-1);
		return resultado;
	}

	@Override
	public String toString() {
		return "Platos [idPlato=" + idPlato + ", nombre=" + nombre + ", Precio=" + Precio + ", descripcion="
				+ descripcion + ", getIdPlato()=" + getIdPlato() + ", getNombre()=" + getNombre() + ", getPrecio()="
				+ getPrecio() + ", getDescripcion()=" + getDescripcion() + "]";
	}

}
