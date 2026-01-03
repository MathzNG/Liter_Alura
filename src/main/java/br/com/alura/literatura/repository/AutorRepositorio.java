package br.com.alura.literatura.repository;

import br.com.alura.literatura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.lang.classfile.constantpool.LongEntry;
import java.util.List;
import java.util.Optional;

public interface AutorRepositorio extends JpaRepository<Autor, Long> {
    Optional<Autor> findByNomeContainingIgnoreCase(String nomeAutor);

    List<Autor> findByFalecimentoGreaterThan(Integer ano);

    @Query("""
    SELECT a FROM Autor a
    WHERE a.nascimento <= :ano
    AND (a.falecimento IS NULL OR a.falecimento > :ano)
""")
    List<Autor> buscarAutoresVivosNoAno(@Param("ano") Integer ano);
}
