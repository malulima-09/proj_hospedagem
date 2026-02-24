package com.projetohospedagem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.projetohospedagem.entities.Aposento;
import com.projetohospedagem.repository.AposentoRepository;

@Service
public class AposentoService {

	private final AposentoRepository repository;

	public AposentoService(AposentoRepository repository) {
		this.repository = repository;
	}

	public Aposento salvar(Aposento aposento) {
		return repository.save(aposento);
	}

	public List<Aposento> listarTodos() {
		return repository.findAll();
	}

	public Aposento buscarPorId(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Aposento atualizar(Long id, Aposento novo) {
		Aposento aposento = repository.findById(id).orElse(null);

		if (aposento != null) {
			aposento.setValor(novo.getValor());
			aposento.setDescricao(novo.getDescricao());
			aposento.setNumero(novo.getNumero());

			return repository.save(aposento);
		}

		return null;
	}

	public void deletar(Long id) {
		repository.deleteById(id);
	}
}
