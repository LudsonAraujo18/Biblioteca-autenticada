package br.ufrn.biblioteca.controller;

import br.ufrn.biblioteca.dto.EditoraRequestDTO;
import br.ufrn.biblioteca.dto.EditoraResponseDTO;
import br.ufrn.biblioteca.entity.Editora;
import br.ufrn.biblioteca.service.EditoraService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/editoras")
public class EditoraController {

    private final EditoraService editoraService;

    public EditoraController(EditoraService editoraService) {
        this.editoraService = editoraService;
    }

    @PostMapping
    public ResponseEntity<EditoraResponseDTO> criar(@Valid @RequestBody EditoraRequestDTO dto) {
        Editora editora = editoraService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(EditoraResponseDTO.fromEntity(editora));
    }

    @GetMapping
    public ResponseEntity<List<EditoraResponseDTO>> buscarTodos() {
        List<Editora> editoras = editoraService.buscarTodos();
        List<EditoraResponseDTO> response = editoras.stream()
            .map(EditoraResponseDTO::fromEntity)
            .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EditoraResponseDTO> buscarPorId(@PathVariable Long id) {
        Editora editora = editoraService.buscarPorId(id);
        return ResponseEntity.ok(EditoraResponseDTO.fromEntity(editora));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EditoraResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody EditoraRequestDTO dto) {
        Editora editora = editoraService.atualizar(id, dto);
        return ResponseEntity.ok(EditoraResponseDTO.fromEntity(editora));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        editoraService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}