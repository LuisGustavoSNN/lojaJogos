package com.dest1.lojaJogos.repository;

import com.dest1.lojaJogos.entities.Jogo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JogoRepository extends JpaRepository<Jogo, Long> {
}
