package com.ejerciciojpa2.clinicaveterinaria.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ejerciciojpa2.clinicaveterinaria.dto.MascotaDuenioDTO;
import com.ejerciciojpa2.clinicaveterinaria.modelo.Duenio;
import com.ejerciciojpa2.clinicaveterinaria.modelo.Mascota;
import com.ejerciciojpa2.clinicaveterinaria.repository.IDuenioRepository;
import com.ejerciciojpa2.clinicaveterinaria.repository.IMascotaRepository;
@Service
public class MascotaDuenioService implements IMascotaDuenioService{
	@Autowired
	IMascotaRepository repoMascota;
	@Autowired
	IDuenioRepository repoDuenio;

	@Override
	public List<MascotaDuenioDTO> traerTodo() {
		List<Mascota> mascotas = repoMascota.findAll();
		List<MascotaDuenioDTO> DtoMascotaDuenio = new ArrayList<MascotaDuenioDTO>();
		for (Mascota mascota : mascotas) {
			MascotaDuenioDTO elemento = new MascotaDuenioDTO();
			elemento.setNombreMascota(mascota.getNombreMascota());
			elemento.setEspecie(mascota.getEspecie());
			elemento.setRaza(mascota.getRaza());

			Duenio duenio = mascota.getDuenio();
			elemento.setNombreDuenio(duenio.getNombreDuenio());
			elemento.setApellidoDuenio(duenio.getApellidoDuenio());

			DtoMascotaDuenio.add(elemento);
		}

		return DtoMascotaDuenio;
	}

}
