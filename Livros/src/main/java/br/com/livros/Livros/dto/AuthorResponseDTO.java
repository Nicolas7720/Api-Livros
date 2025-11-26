package br.com.livros.Livros.dto;

import java.util.List;

public record AuthorResponseDTO(String id, String name, List<String> books) {
}
