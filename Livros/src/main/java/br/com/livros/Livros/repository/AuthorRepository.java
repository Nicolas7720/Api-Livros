package br.com.livros.Livros.repository;

import br.com.livros.Livros.model.Author;
import br.com.livros.Livros.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AuthorRepository extends JpaRepository<Author, UUID> {
    List<Author> findByName(String name);
    Author findByUniqueName(String name);

}
