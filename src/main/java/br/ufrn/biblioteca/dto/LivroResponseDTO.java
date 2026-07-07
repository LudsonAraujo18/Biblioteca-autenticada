package br.ufrn.biblioteca.dto;

import java.util.List;
import java.util.stream.Collectors;

import br.ufrn.biblioteca.entity.Livro;

public class LivroResponseDTO {

    private Long id;
    private String titulo;
    private String isbn;
    private Integer anoPublicacao;
    private Long editoraId;
    private String editoraNome;
    private ResumoLivroDTO resumoLivro;
    private List<AutorDTO> autores;

    public LivroResponseDTO() {}

    public static LivroResponseDTO fromEntity(Livro livro) {
        LivroResponseDTO dto = new LivroResponseDTO();
        dto.setId(livro.getId());
        dto.setTitulo(livro.getTitulo());
        dto.setIsbn(livro.getIsbn());
        dto.setAnoPublicacao(livro.getAnoPublicacao());
        dto.setEditoraId(livro.getEditora().getId());
        dto.setEditoraNome(livro.getEditora().getNome());
        
        if (livro.getResumoLivro() != null) {
            dto.setResumoLivro(new ResumoLivroDTO(livro.getResumoLivro().getId(), livro.getResumoLivro().getTexto()));
        }
        
        if (livro.getAutores() != null) {
            dto.setAutores(livro.getAutores().stream()
                .map(autor -> new AutorDTO(autor.getId(), autor.getNome(), autor.getNacionalidade()))
                .collect(Collectors.toList()));
        }
        
        return dto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public Long getEditoraId() {
        return editoraId;
    }

    public void setEditoraId(Long editoraId) {
        this.editoraId = editoraId;
    }

    public String getEditoraNome() {
        return editoraNome;
    }

    public void setEditoraNome(String editoraNome) {
        this.editoraNome = editoraNome;
    }

    public ResumoLivroDTO getResumoLivro() {
        return resumoLivro;
    }

    public void setResumoLivro(ResumoLivroDTO resumoLivro) {
        this.resumoLivro = resumoLivro;
    }

    public List<AutorDTO> getAutores() {
        return autores;
    }

    public void setAutores(List<AutorDTO> autores) {
        this.autores = autores;
    }

    public static class ResumoLivroDTO {
        private Long id;
        private String texto;

        public ResumoLivroDTO() {}

        public ResumoLivroDTO(Long id, String texto) {
            this.id = id;
            this.texto = texto;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTexto() {
            return texto;
        }

        public void setTexto(String texto) {
            this.texto = texto;
        }
    }

    public static class AutorDTO {
        private Long id;
        private String nome;
        private String nacionalidade;

        public AutorDTO() {}

        public AutorDTO(Long id, String nome, String nacionalidade) {
            this.id = id;
            this.nome = nome;
            this.nacionalidade = nacionalidade;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public String getNacionalidade() {
            return nacionalidade;
        }

        public void setNacionalidade(String nacionalidade) {
            this.nacionalidade = nacionalidade;
        }
    }
}