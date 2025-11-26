package br.com.livros.Livros.service;

import br.com.livros.Livros.dto.CategoryRequestDTO;
import br.com.livros.Livros.dto.CategoryResponseDTO;
import br.com.livros.Livros.model.Category;
import br.com.livros.Livros.repository.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CategoryService {
    private CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryResponseDTO create(CategoryRequestDTO dto){
        Category category = Category.builder().nome(dto.name()).build();

        categoryRepository.save(category);

        return new CategoryResponseDTO(category.getId().toString(), category.getNome());
    }
    public List<CategoryResponseDTO> findAll(){
        return categoryRepository.findAll().stream().map(category -> new CategoryResponseDTO(
                category.getId().toString(), category.getNome()
        )).toList();
    }
    public CategoryResponseDTO findById(UUID id){
        Category category = categoryRepository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Categoria não encontrada"));

        return new CategoryResponseDTO(category.getId().toString(), category.getNome());
    }
    public List<CategoryResponseDTO> findByName(String name){
        return categoryRepository.findAll().stream()
                .filter(c -> c.getNome().toLowerCase().contains(name.toLowerCase()))
                .map(c -> new CategoryResponseDTO(c.getId().toString(), c.getNome()))
                .collect(Collectors.toList());


    }
    public CategoryResponseDTO update (UUID id, CategoryRequestDTO dto){
        Category category = categoryRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria não encontrada"));

        category.setNome(dto.name());

        categoryRepository.save(category);

        return new CategoryResponseDTO(category.getId().toString(), category.getNome());
    }
    public void delete(UUID id){
        Category category = categoryRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria não encontrada"));

        categoryRepository.delete(category);
    }
}
