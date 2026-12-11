package br.com.gestaoalunos.repository;

import br.com.gestaoalunos.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {

    // Buscar cursos pelo título
    boolean existsByTitulo(String titulo);

}
