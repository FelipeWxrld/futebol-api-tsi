package com.example.footballapi;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/match")
public class MatchController {

    private final MatchRepository matchRepository;

    // Injeção de dependência (correta)
    public MatchController(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;
    }

    // Listar todos os jogos
    @GetMapping
    public List<Match> getAll() {
        return matchRepository.findAll();
    }

    // Buscar por time da casa (homeTeam)
    @GetMapping("/search")
    public List<Match> search(@RequestParam String homeTeam) {
        return matchRepository.findByHomeTeamContaining(homeTeam);
    }

    // Criar um novo jogo
    @PostMapping
    public Match create(@RequestBody Match match) {
        return matchRepository.save(match);
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public Match getById(@PathVariable Long id) {
        return matchRepository.findById(id).orElse(null);
    }

    // Deletar por ID
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        matchRepository.deleteById(id);
    }
}