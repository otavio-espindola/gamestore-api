package com.example.gamestore.dto;

import jakarta.validation.constraints.*;

public class GameRequest {
    @NotBlank
    private String desenvolvedora;

    @NotBlank
    private String titulo;

    @NotBlank
    private String genero;

    @NotNull
    @Positive
    private Double preco;
}
