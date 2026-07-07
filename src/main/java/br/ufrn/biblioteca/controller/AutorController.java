package br.ufrn.biblioteca.controller;

import br.ufrn.biblioteca.dto.AutorRequestDTO;
import br.ufrn.biblioteca.dto.AutorResponseDTO;
import br.ufrn.biblioteca.entity.Autor;
import br.ufrn.biblioteca.service.AutorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/autores")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @PostMapping
    public ResponseEntity<AutorResponseDTO> criar(@Valid @RequestBody AutorRequestDTO dto) {
        Autor autor = autorService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(AutorResponseDTO.fromEntity(autor));
    }

    @GetMapping
    public ResponseEntity<List<AutorResponseDTO>> buscarTodos() {
        List<Autor> autores = autorService.buscarTodos();
        List<AutorResponseDTO> response = autores.stream()
            .map(AutorResponseDTO::fromEntity)
            .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AutorResponseDTO> buscarPorId(@PathVariable Long id) {
        Autor autor = autorService.buscarPorId(id);
        return ResponseEntity.ok(AutorResponseDTO.fromEntity(autor));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AutorResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody AutorRequestDTO dto) {
        Autor autor = autorService.atualizar(id, dto);
        return ResponseEntity.ok(AutorResponseDTO.fromEntity(autor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        autorService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}