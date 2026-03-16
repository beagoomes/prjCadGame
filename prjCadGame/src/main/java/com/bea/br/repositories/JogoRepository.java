package com.bea.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bea.br.entities.Jogo;

public interface JogoRepository extends JpaRepository <Jogo, Long> {
	
	

}
