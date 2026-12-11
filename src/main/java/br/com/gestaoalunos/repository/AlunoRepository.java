package br.com.gestaoalunos.repository;

import br.com.gestaoalunos.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    boolean existsByEmail(String email);

    // Verifica e-mail duplicado, ignorando o próprio aluno
    boolean existsByEmailAndIdNot(String email, Long id);
}
