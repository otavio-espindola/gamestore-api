package com.example.gamestore.service;

import com.example.gamestore.exception.GameNotFoundException;
import com.example.gamestore.model.GameModel;
import com.example.gamestore.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<GameModel> listar(){
        return gameRepository.findAll();
    }

    public GameModel buscarPorId(Long id){
        return gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jogo não encotrado!"));
    }

    public GameModel salvar (GameModel game){
        return gameRepository.save(game);
    }

    public void deletar (Long id){
        gameRepository.deleteById(id);
    }

    public GameModel atualizar (Long id, GameModel game){

        GameModel gameExistente = gameRepository.findById(id)
                .orElseThrow(() -> new GameNotFoundException("Jogo não encontrado"));

        gameExistente.setTitulo(game.getTitulo());
        gameExistente.setGenero(game.getGenero());
        gameExistente.setDesenvolvedora(game.getDesenvolvedora());
        gameExistente.setAnoLancamento(game.getAnoLancamento());

        return gameRepository.save(gameExistente);
    }
}
