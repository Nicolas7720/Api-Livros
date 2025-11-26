package br.com.livros.Livros.dto;

import br.com.livros.Livros.model.Book;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record AuthorRequestDTO(
        @NotBlank(message = "O nome do autor não pode estar em branco!")
        String name,
        @Valid
        List<BookRequestDTO> books) {
}
