package br.ufrn.biblioteca.dto;

import br.ufrn.biblioteca.entity.Autor;

public class AutorResponseDTO {

    private Long id;
    private String nome;
    private String nacionalidade;

    public AutorResponseDTO() {}

    public static AutorResponseDTO fromEntity(Autor autor) {
        AutorResponseDTO dto = new AutorResponseDTO();
        dto.setId(autor.getId());
        dto.setNome(autor.getNome());
        dto.setNacionalidade(autor.getNacionalidade());
        return dto;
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