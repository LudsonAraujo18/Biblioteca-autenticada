package br.ufrn.biblioteca.service;

import br.ufrn.biblioteca.dto.EditoraRequestDTO;
import br.ufrn.biblioteca.entity.Editora;
import br.ufrn.biblioteca.exception.ResourceNotFoundException;
import br.ufrn.biblioteca.repository.EditoraRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EditoraService {

    private final EditoraRepository editoraRepository;

    public EditoraService(EditoraRepository editoraRepository) {
        this.editoraRepository = editoraRepository;
    }

    @Transactional
    public Editora criar(EditoraRequestDTO dto) {
        Editora editora = new Editora(dto.getNome(), dto.getCnpj());
        return editoraRepository.save(editora);
    }

    public List<Editora> buscarTodos() {
        return editoraRepository.findAll();
    }

    public Editora buscarPorId(Long id) {
        return editoraRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Editora não encontrada com ID: " + id));
    }

    @Transactional
    public Editora atualizar(Long id, EditoraRequestDTO dto) {
        Editora editora = buscarPorId(id);
        editora.setNome(dto.getNome());
        editora.setCnpj(dto.getCnpj());
        return editoraRepository.save(editora);
    }

    @Transactional
    public void excluir(Long id) {
        Editora editora = buscarPorId(id);
        editoraRepository.delete(editora);
    }
}