package com.giovanna.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.giovanna.br.entities.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

}
