package br.com.livros.Livros.controller;

import br.com.livros.Livros.dto.CategoryRequestDTO;
import br.com.livros.Livros.dto.CategoryResponseDTO;
import br.com.livros.Livros.model.Category;
import br.com.livros.Livros.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/books/category")
public class CategoryController {
    private CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CategoryResponseDTO> create(@Valid @RequestBody CategoryRequestDTO dto){
        return ResponseEntity.status(201).body(service.create(dto));

    }
    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> findById(@PathVariable("id") UUID id){
        var category = service.findById(id);
        if (category.id().isEmpty()){
            return ResponseEntity.ok(category);
        } else {
            return ResponseEntity.notFound().build();

        }
    }
    @GetMapping("/nome/{name}")
    public ResponseEntity<List<CategoryResponseDTO>> findByName (@PathVariable("name") String name){
        List<CategoryResponseDTO> categories = service.findByName(name);
        if (categories.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(categories);
    }
    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> update(@PathVariable("id") UUID id, @RequestBody CategoryRequestDTO dto){
            return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") UUID id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
