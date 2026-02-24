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

import com.projetohospedagem.entities.Aposento;
import com.projetohospedagem.service.AposentoService;

@RestController
@RequestMapping("/aposentos")
public class AposentoController {

	private final AposentoService service;

	public AposentoController(AposentoService service) {
		this.service = service;
	}

	@PostMapping
	public Aposento salvar(@RequestBody Aposento aposento) {
		return service.salvar(aposento);
	}

	@GetMapping
	public List<Aposento> listarTodos() {
		return service.listarTodos();
	}

	@GetMapping("/{id}")
	public Aposento buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

	@PutMapping("/{id}")
	public Aposento atualizar(@PathVariable Long id, @RequestBody Aposento aposento) {
		return service.atualizar(id, aposento);
	}

	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		service.deletar(id);
	}
}