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

import com.projetohospedagem.entities.Funcionario;
import com.projetohospedagem.service.FuncionarioService;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

	private final FuncionarioService service;

	public FuncionarioController(FuncionarioService service) {
		this.service = service;
	}

	@PostMapping
	public Funcionario salvar(@RequestBody Funcionario funcionario) {
		return service.salvar(funcionario);
	}

	@GetMapping
	public List<Funcionario> listarTodos() {
		return service.listarTodos();
	}

	@GetMapping("/{id}")
	public Funcionario buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

	@PutMapping("/{id}")
	public Funcionario atualizar(@PathVariable Long id, @RequestBody Funcionario funcionario) {
		return service.atualizar(id, funcionario);
	}

	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		service.deletar(id);
	}
}