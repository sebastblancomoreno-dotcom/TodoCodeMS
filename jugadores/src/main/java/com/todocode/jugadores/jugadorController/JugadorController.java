package com.todocode.jugadores.jugadorController;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.todocode.jugadores.jugadorRepository.JugadorRepository;
import com.todocode.jugadores.model.Jugador;

@RestController
public class JugadorController {

	JugadorRepository repo;
	
	//Inyectamos por constructor el repo
	public JugadorController(JugadorRepository repo) {
		this.repo= repo;
	}

	@PostMapping("/insertarjugadores")
	public float devuelvePesoMedio(@RequestBody List<Jugador>jugadores) {
		System.out.println(jugadores);
		float resultado = repo.insertarJugadores(jugadores);
			
		return resultado;
	}

}
