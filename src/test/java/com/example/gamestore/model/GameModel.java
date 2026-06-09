package com.example.gamestore.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class GameModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String desenvolvedora;

    private String genero;

    private Integer anoLancamento;

    private Double nota;
}