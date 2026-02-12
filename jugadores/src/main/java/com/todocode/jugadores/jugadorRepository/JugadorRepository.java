package com.todocode.jugadores.jugadorRepository;

//import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.todocode.jugadores.model.Jugador;

@Repository
public class JugadorRepository {

	//public List<Jugador> jugadores = new ArrayList<>();

	public float insertarJugadores(List<Jugador> nuevosJugadores) {
		float pesoMedio = 0F;
		for (Jugador jugador : nuevosJugadores) {
			//jugadores.add(jugador);
			pesoMedio += jugador.getPeso();
		}
		pesoMedio = pesoMedio / 5f;
		return pesoMedio;
	}

}
