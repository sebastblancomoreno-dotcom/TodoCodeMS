package com.todocode.triangulo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.todocode.triangulo.model.Triangulo;

@RestController
public class TrianguloController {
	@GetMapping("/triangulo")
	public String getMethodName(@RequestBody Triangulo triangulo) {
		return "El resultado del triangulo con altura " + triangulo.getAltura() + " y base " + triangulo.getBase()
				+ " es: " + triangulo.getArea(triangulo.getAltura(), triangulo.getBase());
	}

}
