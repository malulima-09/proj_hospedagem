package com.projetohospedagem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.projetohospedagem.entities.Funcionario;
import com.projetohospedagem.repository.FuncionarioRepository;

@Service
public class FuncionarioService {

	private final FuncionarioRepository repository;

	public FuncionarioService(FuncionarioRepository repository) {
		this.repository = repository;
	}

	public Funcionario salvar(Funcionario funcionario) {
		return repository.save(funcionario);
	}

	public List<Funcionario> listarTodos() {
		return repository.findAll();
	}

	public Funcionario buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Funcionario atualizar(Long id, Funcionario novo) {
		Funcionario funcionario = repository.findById(id).orElse(null);

		if (funcionario != null) {
			funcionario.setNome(novo.getNome());
			funcionario.setCargo(novo.getCargo());
			funcionario.setSalario(novo.getSalario());
			funcionario.setCpf(novo.getCpf());
			funcionario.setTelefone(novo.getTelefone());

			return repository.save(funcionario);
		}

		return null;
	}

	public void deletar(Long id) {
		repository.deleteById(id);
	}
}