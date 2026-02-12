package com.ejercicios.todocodespring.helloworld.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.ejercicios.todocodespring.helloworld.HelloWorldApp;
import com.ejercicios.todocodespring.helloworld.clases.Cliente;
import com.ejercicios.todocodespring.helloworld.clases.Paciente;
import com.ejercicios.todocodespring.helloworld.clases.Platos;

@RestController
public class HelloController {

    private final HelloWorldApp helloWorldApp;

    HelloController(HelloWorldApp helloWorldApp) {
        this.helloWorldApp = helloWorldApp;
    }

	@GetMapping("/hello/{name}")
	public String sayName(@PathVariable String name) {
		return "Tu nombre es " + name;
	}

	@GetMapping("more/{nombre}/{edad}/{sexo}")
	public String sayMore(@PathVariable String nombre, @PathVariable int edad, @PathVariable String sexo) {
		return String.format("nombre: %s, edad: %s, sexo: %s", nombre, edad, sexo);
	}

	@GetMapping("suma/{num1}/{num2}")
	public String sumaNumeros(@PathVariable int num1, @PathVariable int num2) {
		return "El resultado es :" + (num1 + num2);
	}

	@GetMapping("/imc/")
	public String resultadoImc(@RequestParam double imc) {
		String resul;
		if (imc >= 1 && imc < 18.5) {
			resul = "Peso Insuficiente";
		} else if (imc > 18.6 && imc < 24.9) {
			resul = "Peso normal";
		} else if (imc >= 25 && imc < 28.9) {
			resul = "Sobrepeso";
		} else if (imc > 30) {
			resul = "Obesidad";
		} else {
			resul = "Valor no valido";
		}
		return "El resultado es : " + resul;
	}

	@GetMapping("/conversor litros")
	public String galonesToLitro(@RequestParam float galones) {
		final float litro = 3.78541f;
		return "El resultado en litros es :" + (galones * litro);
	}

	// ENVIA DATOS POR PARTE DEL CLIENTE DESDE UNA PETICION EN POSTMAN EN FORMATO
	// JSON
	@PostMapping("/cliente/")
	public void nuevoCliente(@RequestBody Cliente cli) {
		System.out.println(
				"El cliente con id " + cli.getId() + " es: " + cli.getNombre() + " ,apellido: " + cli.getApellido());

	}

	// traer datos de obejtos en una solicitud GET en POSTMAN
	@GetMapping("cliente/traer")
	@ResponseBody
	public List<Cliente> devuelveClientes() {
		List<Cliente> listaCliente = new ArrayList<Cliente>();
		listaCliente.add(new Cliente(2L, "Lolo", "Perez"));
		listaCliente.add(new Cliente(3L, "Lalo", "Peroz"));
		listaCliente.add(new Cliente(5L, "Lili", "Peroz"));

		return listaCliente;
	}
//PERSONALIZAR LA RESPONSE CON RESPONSE ENTITY
	@GetMapping("/pruebaresponse")
	ResponseEntity<String> traerRespuesta() {

		return new ResponseEntity<>("Esto es un mensaje Response Entity", HttpStatus.BAD_GATEWAY);

	}
	@GetMapping("/menu")
	public Platos devuelvePlatoMenu(@RequestParam int idPlatoMenu){
		Platos menu = new Platos();
		return menu.devuelvePlato(idPlatoMenu); 
	
	
		}
	
	//EJERCICIO PACIENTES
	//Los pacientes se generan aleatoriamente al llamar al endpoint pacientes
	//menores no funciona hasta que no se llama a pacientes
	//siempre que se vuelve a llmar a mayores la lista se resetea
	
	private List<Paciente> totalPacientes;
	
	@GetMapping("/pacientes")
	public List<Paciente> devuelvePacientes() {
		this.totalPacientes=Paciente.crearListaPacientes();
		return totalPacientes;
	}
	
	@GetMapping("pacientes/menores")
	public List<Paciente> devuelvePacientesMenores() {
		return Paciente.pacientesMenores(this.totalPacientes);
		 
	}
		
	}

