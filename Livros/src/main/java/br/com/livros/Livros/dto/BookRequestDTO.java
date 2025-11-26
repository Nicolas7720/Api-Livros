package br.com.livros.Livros.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

public record BookRequestDTO(
        @NotBlank(message = "O nome não pode estar em branco")
        String title,
        @NotBlank(message = "O ISBN não pode estar em branco")
        @Pattern(regexp = "\\d{13}", message = "O ISBN deve ter 13 digitos numerocos")
        String isbn,
        String sumary,
        LocalDate pubishedDate,
        @NotBlank String nameAutor,
        @NotEmpty Set<UUID> categoryIds
) {
}
