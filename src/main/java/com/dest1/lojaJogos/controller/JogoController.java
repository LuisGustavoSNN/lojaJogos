package com.dest1.lojaJogos.controller;

import com.dest1.lojaJogos.entities.Jogo;
import com.dest1.lojaJogos.repository.JogoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/jogos")
public class JogoController {

    private final JogoRepository jogoRepository;

    public JogoController(JogoRepository jogoRepository) {
        this.jogoRepository = jogoRepository;
    }

    @GetMapping
    public List<Jogo> listar() {
        return jogoRepository.findAll();
    }

    @PostMapping
    public Jogo cadastrar(@RequestBody Jogo jogo) {
        return jogoRepository.save(jogo);
    }
}
