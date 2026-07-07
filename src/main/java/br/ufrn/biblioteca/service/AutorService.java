package br.ufrn.biblioteca.service;

import br.ufrn.biblioteca.dto.AutorRequestDTO;
import br.ufrn.biblioteca.entity.Autor;
import br.ufrn.biblioteca.exception.ResourceNotFoundException;
import br.ufrn.biblioteca.repository.AutorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    @Transactional
    public Autor criar(AutorRequestDTO dto) {
        Autor autor = new Autor(dto.getNome(), dto.getNacionalidade());
        return autorRepository.save(autor);
    }

    public List<Autor> buscarTodos() {
        return autorRepository.findAll();
    }

    public Autor buscarPorId(Long id) {
        return autorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com ID: " + id));
    }

    @Transactional
    public Autor atualizar(Long id, AutorRequestDTO dto) {
        Autor autor = buscarPorId(id);
        autor.setNome(dto.getNome());
        autor.setNacionalidade(dto.getNacionalidade());
        return autorRepository.save(autor);
    }

    @Transactional
    public void excluir(Long id) {
        Autor autor = buscarPorId(id);
        autorRepository.delete(autor);
    }
}