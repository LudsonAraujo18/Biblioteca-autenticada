package br.ufrn.biblioteca.service;

import br.ufrn.biblioteca.dto.LivroRequestDTO;
import br.ufrn.biblioteca.entity.Autor;
import br.ufrn.biblioteca.entity.Editora;
import br.ufrn.biblioteca.entity.Livro;
import br.ufrn.biblioteca.entity.ResumoLivro;
import br.ufrn.biblioteca.exception.ResourceNotFoundException;
import br.ufrn.biblioteca.repository.AutorRepository;
import br.ufrn.biblioteca.repository.EditoraRepository;
import br.ufrn.biblioteca.repository.LivroRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final EditoraRepository editoraRepository;
    private final AutorRepository autorRepository;

    public LivroService(LivroRepository livroRepository, EditoraRepository editoraRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.editoraRepository = editoraRepository;
        this.autorRepository = autorRepository;
    }

    @Transactional
    public Livro criar(LivroRequestDTO dto) {
        Editora editora = editoraRepository.findById(dto.getEditoraId())
            .orElseThrow(() -> new ResourceNotFoundException("Editora não encontrada com ID: " + dto.getEditoraId()));

        Livro livro = new Livro();
        livro.setTitulo(dto.getTitulo());
        livro.setIsbn(dto.getIsbn());
        livro.setAnoPublicacao(dto.getAnoPublicacao());
        livro.setEditora(editora);

        if (dto.getTextoResumo() != null && !dto.getTextoResumo().isBlank()) {
            ResumoLivro resumoLivro = new ResumoLivro(dto.getTextoResumo());
            livro.setResumoLivro(resumoLivro);
        }

        return livroRepository.save(livro);
    }

    public Page<Livro> buscarTodos(Pageable pageable) {
        return livroRepository.findAll(pageable);
    }

    public Livro buscarPorId(Long id) {
        return livroRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Livro não encontrado com ID: " + id));
    }

    @Transactional
    public Livro atualizar(Long id, LivroRequestDTO dto) {
        Livro livro = buscarPorId(id);
        
        Editora editora = editoraRepository.findById(dto.getEditoraId())
            .orElseThrow(() -> new ResourceNotFoundException("Editora não encontrada com ID: " + dto.getEditoraId()));

        livro.setTitulo(dto.getTitulo());
        livro.setIsbn(dto.getIsbn());
        livro.setAnoPublicacao(dto.getAnoPublicacao());
        livro.setEditora(editora);

        if (livro.getResumoLivro() != null) {
            livro.getResumoLivro().setTexto(dto.getTextoResumo());
        } else if (dto.getTextoResumo() != null && !dto.getTextoResumo().isBlank()) {
            ResumoLivro resumoLivro = new ResumoLivro(dto.getTextoResumo());
            livro.setResumoLivro(resumoLivro);
        }

        return livroRepository.save(livro);
    }

    @Transactional
    public void excluir(Long id) {
        Livro livro = buscarPorId(id);
        livroRepository.delete(livro);
    }

    @Transactional
    public Livro associarAutor(Long livroId, Long autorId) {
        Livro livro = buscarPorId(livroId);
        Autor autor = autorRepository.findById(autorId)
            .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com ID: " + autorId));

        livro.addAutor(autor);
        return livroRepository.save(livro);
    }
}