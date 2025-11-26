package br.com.livros.Livros.mapper;

import br.com.livros.Livros.dto.AuthorRequestDTO;
import br.com.livros.Livros.dto.AuthorResponseDTO;
import br.com.livros.Livros.dto.BookResponseDTO;
import br.com.livros.Livros.model.Author;
import br.com.livros.Livros.model.Book;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class AuthorMapper {
    public Author toModel (AuthorRequestDTO dto){
        Author author = new Author();
        author.setId(UUID.randomUUID());
        author.setName(dto.name());
        return author;
    }
    public AuthorResponseDTO toDTO(Author author, List<Book> books){
        List<String> ListaDeLivros = books.stream().map(book -> book.getTitle()).toList();
        return new AuthorResponseDTO(
                author.getId().toString(),
                author.getName(),
                ListaDeLivros
        );
    }
}
