package com.marina.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.marina.br.entities.Jogo;

public interface JogoRepository extends JpaRepository<Jogo, Long> {

}
