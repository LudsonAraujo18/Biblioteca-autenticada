package br.ufrn.biblioteca.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "resumo_livro")
public class ResumoLivro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String texto;

    @OneToOne(mappedBy = "resumoLivro")
    private Livro livro;

    public ResumoLivro() {}

    public ResumoLivro(String texto) {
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

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }
}