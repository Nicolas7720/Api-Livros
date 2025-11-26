package br.com.livros.Livros.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "livros")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false, name = "titulo")
    private String title;
    @Column(nullable = false, length = 20, unique = true)
    private String isbn;
    @Column(columnDefinition = "TEXT")
    private String sumary;
    private LocalDate pubishedDate;

    @ManyToOne(fetch = FetchType.LAZY)
    private Author author;

    @ManyToMany
    @JoinTable(name = "book_category", joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id"))
    private Set<Category> categories = new HashSet<>();


    public Book(@NotBlank(message = "O nome não pode estar em branco") String title, @NotBlank(message = "O ISBN não pode estar em branco") @Pattern(regexp = "\\d{13}", message = "O ISBN deve ter 13 digitos numerocos") String isbn, String sumary, Author author) {
    }

    public Book(@NotBlank(message = "O nome não pode estar em branco") String title, @NotBlank(message = "O ISBN não pode estar em branco") @Pattern(regexp = "\\d{13}", message = "O ISBN deve ter 13 digitos numerocos") String isbn, String sumary, LocalDate localDate, Author author, List<Category> categories) {
    }
}
