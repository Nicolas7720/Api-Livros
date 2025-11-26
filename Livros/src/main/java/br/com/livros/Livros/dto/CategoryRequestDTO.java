package br.com.livros.Livros.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoryRequestDTO(
        @NotBlank(message = "O nome da categoria não pode estar em branco!") String name) {
}
