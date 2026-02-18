package com.ejerciciojpa2.clinicaveterinaria.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejerciciojpa2.clinicaveterinaria.dto.MascotaDuenioDTO;
import com.ejerciciojpa2.clinicaveterinaria.service.IDuenioService;
import com.ejerciciojpa2.clinicaveterinaria.service.IMascotaDuenioService;
import com.ejerciciojpa2.clinicaveterinaria.service.IMascotaService;
@RestController
public class MascotaDuenioController {
	
	@Autowired
	IMascotaService servMascota;
	@Autowired
	IDuenioService serDuenio;
	@Autowired
	IMascotaDuenioService  serMascDuenio;

	@GetMapping("listarMascotaDuenio")
	public List<MascotaDuenioDTO> traerListado() {
		
		return serMascDuenio.traerTodo();
	}
}
