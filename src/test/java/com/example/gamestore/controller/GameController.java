package com.example.gamestore.controller;

import com.example.gamestore.model.GameModel;
import com.example.gamestore.service.GameService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gamestore")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }
    @GetMapping
    public List<GameModel> listarTodos(){
        return gameService.listar();
    }
    @GetMapping("/{id}")
    public GameModel buscarPorId(Long id){
        return gameService.buscarPorId(id);
    }
    @PostMapping
    public GameModel salvar(@Valid @RequestBody GameModel game){
        return gameService.salvar(game);
    }
    @DeleteMapping("/{id}")
    public void deletar(Long id){
        gameService.deletar(id);
    }
    @PutMapping("/{id}")
    public GameModel atualizar (Long id, GameModel game){
        return gameService.atualizar(id, game);
    }
}
