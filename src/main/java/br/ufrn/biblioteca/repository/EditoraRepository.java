package br.ufrn.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.ufrn.biblioteca.entity.Editora;

@Repository
public interface EditoraRepository extends JpaRepository<Editora, Long> {
}