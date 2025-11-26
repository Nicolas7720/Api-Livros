package br.com.livros.Livros.service;

import br.com.livros.Livros.dto.BookRequestDTO;
import br.com.livros.Livros.dto.BookResponseDTO;
import br.com.livros.Livros.model.Author;
import br.com.livros.Livros.model.Book;
import br.com.livros.Livros.model.Category;
import br.com.livros.Livros.repository.AuthorRepository;
import br.com.livros.Livros.repository.BookRepository;
import br.com.livros.Livros.repository.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BookService {
    private AuthorRepository authorRepository;
    private CategoryRepository categoryRepository;
    private BookRepository bookRepository;

    public BookService(AuthorRepository authorRepository, CategoryRepository categoryRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.categoryRepository = categoryRepository;
        this.bookRepository = bookRepository;
    }
    public BookResponseDTO create(BookRequestDTO dto){
        Author author = authorRepository.findByUniqueName(dto.nameAutor());
        Set<Category> categories = dto.categoryIds().stream()
                .map(id -> categoryRepository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Categoria não encontrada")))
                .collect(Collectors.toSet());
        Book book = Book.builder()
                .title(dto.title())
                .isbn(dto.isbn())
                .sumary(dto.sumary())
                .pubishedDate(dto.pubishedDate())
                .author(author)
                .categories(categories)
                .build();
        bookRepository.save(book);
        return new BookResponseDTO(book.getId().toString(), book.getTitle(), book.getSumary(), book.getPubishedDate(), book.getIsbn(),
                book.getAuthor(), book.getCategories().stream().map(b -> b.getNome()).collect(Colle));
}
