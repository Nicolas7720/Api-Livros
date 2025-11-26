package br.com.livros.Livros.service;

import br.com.livros.Livros.dto.AuthorRequestDTO;
import br.com.livros.Livros.dto.AuthorResponseDTO;
import br.com.livros.Livros.mapper.AuthorMapper;
import br.com.livros.Livros.model.Author;
import br.com.livros.Livros.model.Book;
import br.com.livros.Livros.repository.AuthorRepository;
import br.com.livros.Livros.repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AuthorService {
    private AuthorRepository authorRepository;
    private AuthorMapper mapper;
    private BookRepository bookRepository;

    public AuthorService(AuthorRepository authorRepository, AuthorMapper mapper, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.mapper = mapper;
        this.bookRepository = bookRepository;
    }

    public AuthorResponseDTO create(AuthorRequestDTO dto){
        Author author = mapper.toModel(dto);
        authorRepository.save(author);
        return mapper.toDTO(author, author.getBooks());
    }

    public List<AuthorResponseDTO> findAll(){
        return authorRepository.findAll().stream().map(a -> new AuthorResponseDTO(a.getId().toString(), a.getName(), a.getBooks().stream()
                .map(b -> b.getTitle()).toList())).toList();
    }
    public AuthorResponseDTO findById(UUID id){
        Author author = authorRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor não encontrado"));
        return new AuthorResponseDTO(author.getId().toString(), author.getName(), author.getBooks().stream()
                .map(b -> b.getTitle()).toList());
    }
    public List<AuthorResponseDTO> fingByName(String name){
        List<Author> authors = authorRepository.findByName(name);
        return authors.stream()
                .filter(a -> a.getName().toLowerCase().contains(name.toLowerCase()))
                .map(a -> new AuthorResponseDTO(a.getId().toString(), a.getName(),
                        a.getBooks().stream().map(b -> b.getTitle()).collect(Collectors.toList())))
                .collect(Collectors.toList());
    }
    public AuthorResponseDTO atualizar(UUID id, AuthorRequestDTO dto){
        Author author = authorRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor não encontrado"));
        author.setName(dto.name());
        if (dto.books().isEmpty()){
            List<Book> books = dto.books().stream().map(b -> new Book(
                    b.title(),
                    b.isbn(),
                    b.sumary(),
                    author
            )).toList();
            author.setBooks(books);
        }

        authorRepository.save(author);
        return new AuthorResponseDTO(author.getId().toString(), author.getName(), author.getBooks().stream()
                .map(b -> b.getTitle()).toList());
    }
    public void delete(UUID id){
        Author author = authorRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor não encontrado"));
        authorRepository.delete(author);
    }
}
