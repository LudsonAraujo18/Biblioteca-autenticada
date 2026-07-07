package br.ufrn.biblioteca.dto;

import br.ufrn.biblioteca.entity.Editora;

public class EditoraResponseDTO {

    private Long id;
    private String nome;
    private String cnpj;

    public EditoraResponseDTO() {}

    public static EditoraResponseDTO fromEntity(Editora editora) {
        EditoraResponseDTO dto = new EditoraResponseDTO();
        dto.setId(editora.getId());
        dto.setNome(editora.getNome());
        dto.setCnpj(editora.getCnpj());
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

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
}