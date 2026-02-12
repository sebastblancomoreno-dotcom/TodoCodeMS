package com.ejercicios.todocodespring.helloworld.clases;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Paciente {
	private Integer id;
	private String dni;
	private String nombre;
	private String apellido;
	private LocalDate fechaNac;
	private static List<Paciente> pacientes = new ArrayList<Paciente>();

	public Paciente() {
	}

	public Paciente(Integer id, String dni, String nombre, String apellido, LocalDate fechaNac,
			List<Paciente> pacientes) {
		super();
		this.id = id;
		this.dni = dni;
		this.nombre = nombre;
		this.apellido = apellido;
		this.fechaNac = fechaNac;
		this.pacientes=crearListaPacientes();

	}

	// Metodos para generar Pacientes aleatorios
	public static String generarDNI() {
		Random random = new Random();
		final String LETRAS = "TRWAGMYFPDXBNJZSQVHLCKE";
		// Generar número entre 0 y 99.999.999
		int numero = random.nextInt(100_000_000);

		// Formatear con ceros a la izquierda (8 dígitos)
		String numeroFormateado = String.format("%08d", numero);

		// Calcular letra
		char letra = LETRAS.charAt(numero % 23);

		return numeroFormateado + "-" + letra;
	}

	private static LocalDate generarFechaAleatoria() {
		LocalDate inicio = LocalDate.of(1967, 1, 1);
		LocalDate hoy = LocalDate.now();

		long diasEntre = ChronoUnit.DAYS.between(inicio, hoy);

		long diasAleatorios = ThreadLocalRandom.current().nextLong(diasEntre + 1);

		return inicio.plusDays(diasAleatorios);
	}

	private static final Random random = new Random();

	private static String generarNombre() {
		final String[] NOMBRES = { "Carlos", "Lucía", "Miguel", "Sofía", "Javier", "Elena", "Daniel", "Paula", "David",
				"Laura", "Alejandro", "Carmen", "Álvaro", "Marta", "Rubén" };
		return NOMBRES[random.nextInt(NOMBRES.length)];
	}

	private static String generarApellido() {
		final String[] APELLIDOS = { "García", "Martínez", "López", "Sánchez", "Pérez", "González", "Rodríguez",
				"Fernández", "Gómez", "Díaz", "Moreno", "Álvarez", "Romero", "Navarro", "Torres" };

		return APELLIDOS[random.nextInt(APELLIDOS.length)];
	}

	@Override
	public String toString() {
		return "Paciente [id=" + id + ", dni=" + dni + ", nombre=" + nombre + ", Apellido=" + apellido + ", fechaNac="
				+ fechaNac + ", pacientes=" + pacientes + "]";
	}

	public static List<Paciente> crearListaPacientes() {
        int cantidad;
		for (cantidad = 1; cantidad < 50; cantidad++) {
			Paciente paciente = new Paciente();
			pacientes.add(paciente);
			paciente.id = cantidad;
			paciente.nombre = generarNombre();
			paciente.apellido = generarApellido();
			paciente.dni = generarDNI();
			paciente.fechaNac = generarFechaAleatoria();
		}
		return pacientes;
	}

	public static List<Paciente> pacientesMenores(List <Paciente> pacientes) {
		List<Paciente> menores = new ArrayList<>();
		for (Paciente paciente : pacientes) {
			int edad = Period.between(paciente.getFechaNac(), LocalDate.now()).getYears();

			if (edad < 18) {
				menores.add(paciente);
			}
		}

		return menores;
	}
}
