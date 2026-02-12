package com.todocode.triangulo.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Triangulo {
	private Double altura;
	private Double base;

	public Triangulo(Double altura, Double base) {
		this.altura = altura;
		this.base = base;
	}

	public Triangulo() {
	}

	public Double getArea(Double base, Double altura) {
		return base * altura;
	}
}
