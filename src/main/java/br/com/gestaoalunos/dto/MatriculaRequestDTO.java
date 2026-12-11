package br.com.gestaoalunos.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public class MatriculaRequestDTO {

    @NotNull(message = "A data da matrícula é obrigatória")
    private LocalDate dataMatricula;

    @NotNull(message = "O ID do aluno é obrigatório")
    @Positive(message = "O ID do aluno deve ser positivo")
    private Long alunoId;

    @NotNull(message = "O ID do curso é obrigatório")
    @Positive(message = "O ID do curso deve ser positivo")
    private Long cursoId;

    // Getters e Setters

    public LocalDate getDataMatricula() {
        return dataMatricula;
    }

    public void setDataMatricula(LocalDate dataMatricula) {
        this.dataMatricula = dataMatricula;
    }

    public Long getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }
}
