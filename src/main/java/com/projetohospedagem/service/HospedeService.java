package com.projetohospedagem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.projetohospedagem.entities.Hospede;
import com.projetohospedagem.repository.HospedeRepository;

@Service
public class HospedeService {

	private final HospedeRepository repository;

	public HospedeService(HospedeRepository repository) {
		this.repository = repository;
	}

	public Hospede salvar(Hospede hospede) {
		return repository.save(hospede);
	}

	public List<Hospede> listarTodos() {
		return repository.findAll();
	}

	public Hospede buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Hospede atualizar(Long id, Hospede novo) {
		Hospede hospede = repository.findById(id).orElse(null);

		if (hospede != null) {
			hospede.setNome(novo.getNome());
			hospede.setCpf(novo.getCpf());
			hospede.setRg(novo.getRg());
			hospede.setTelefone(novo.getTelefone());

			return repository.save(hospede);
		}

		return null;
	}

	public void deletar(Long id) {
		repository.deleteById(id);
	}
}
