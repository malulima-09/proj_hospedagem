package com.projetohospedagem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetohospedagem.entities.Hospede;
import com.projetohospedagem.service.HospedeService;

@RestController
@RequestMapping("/hospedes")
public class HospedeController {

	private final HospedeService service;

	public HospedeController(HospedeService service) {
		this.service = service;
	}

	@PostMapping
	public Hospede salvar(@RequestBody Hospede hospede) {
		return service.salvar(hospede);
	}

	@GetMapping
	public List<Hospede> listarTodos() {
		return service.listarTodos();
	}

	@GetMapping("/{id}")
	public Hospede buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

	@PutMapping("/{id}")
	public Hospede atualizar(@PathVariable Long id, @RequestBody Hospede hospede) {
		return service.atualizar(id, hospede);
	}

	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		service.deletar(id);
	}
}