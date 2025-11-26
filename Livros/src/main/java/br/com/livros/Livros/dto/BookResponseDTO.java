package br.com.livros.Livros.dto;

import java.time.LocalDate;
import java.util.Set;

public record BookResponseDTO(
        String title,
        String isbn,
        String sumary,
        LocalDate pubishedDate,
        String authorName,
        List<String> categoryNames
) {
}
