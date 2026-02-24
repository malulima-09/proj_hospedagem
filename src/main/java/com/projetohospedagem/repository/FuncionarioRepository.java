package com.projetohospedagem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetohospedagem.entities.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

}
