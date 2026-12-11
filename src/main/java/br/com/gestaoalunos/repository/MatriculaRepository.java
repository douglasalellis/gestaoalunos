package br.com.gestaoalunos.repository;

import br.com.gestaoalunos.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    // Verifica matrícula duplicada
    boolean existsByAluno_IdAndCurso_Id(Long alunoId, Long cursoId);

    // Verifica duplicidade durante uma atualização
    boolean existsByAluno_IdAndCurso_IdAndIdNot(
            Long alunoId, Long cursoId, Long id);

    // Verifica se existem matrículas vinculadas ao aluno
    boolean existsByAluno_Id(Long alunoId);

    // Verifica se existem matrículas vinculadas ao curso
    boolean existsByCurso_Id(Long cursoId);
}
