package br.com.alura.literatura.repository;

import br.com.alura.literatura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LivroRepositorio extends JpaRepository<Livro, Long> {
    Optional<Livro> findByTituloContainingIgnoreCase(String nomeLivro);

    List<Livro> findByIdiomaContainingIgnoreCase(String idioma);
}
