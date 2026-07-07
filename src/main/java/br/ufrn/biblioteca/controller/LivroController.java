package br.ufrn.biblioteca.controller;

import br.ufrn.biblioteca.dto.LivroRequestDTO;
import br.ufrn.biblioteca.dto.LivroResponseDTO;
import br.ufrn.biblioteca.entity.Livro;
import br.ufrn.biblioteca.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @PostMapping
    public ResponseEntity<LivroResponseDTO> criar(@Valid @RequestBody LivroRequestDTO dto) {
        Livro livro = livroService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(LivroResponseDTO.fromEntity(livro));
    }

    @GetMapping
    public ResponseEntity<Page<LivroResponseDTO>> buscarTodos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Livro> livros = livroService.buscarTodos(pageable);
        Page<LivroResponseDTO> response = livros.map(LivroResponseDTO::fromEntity);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroResponseDTO> buscarPorId(@PathVariable Long id) {
        Livro livro = livroService.buscarPorId(id);
        return ResponseEntity.ok(LivroResponseDTO.fromEntity(livro));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivroResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody LivroRequestDTO dto) {
        Livro livro = livroService.atualizar(id, dto);
        return ResponseEntity.ok(LivroResponseDTO.fromEntity(livro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        livroService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{livroId}/autores/{autorId}")
    public ResponseEntity<LivroResponseDTO> associarAutor(@PathVariable Long livroId, @PathVariable Long autorId) {
        Livro livro = livroService.associarAutor(livroId, autorId);
        return ResponseEntity.ok(LivroResponseDTO.fromEntity(livro));
    }
}