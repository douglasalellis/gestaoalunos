package br.com.gestaoalunos.dto;

import java.time.LocalDate;

public class MatriculaResponseDTO {

    private Long id;
    private LocalDate dataMatricula;

    private Long alunoId;
    private String alunoNome;

    private Long cursoId;
    private String cursoTitulo;

    // Construtor vazio
    public MatriculaResponseDTO() {
    }

    // Construtor completo
    public MatriculaResponseDTO(
            Long id,
            LocalDate dataMatricula,
            Long alunoId,
            String alunoNome,
            Long cursoId,
            String cursoTitulo) {

        this.id = id;
        this.dataMatricula = dataMatricula;
        this.alunoId = alunoId;
        this.alunoNome = alunoNome;
        this.cursoId = cursoId;
        this.cursoTitulo = cursoTitulo;
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getAlunoNome() {
        return alunoNome;
    }

    public void setAlunoNome(String alunoNome) {
        this.alunoNome = alunoNome;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public String getCursoTitulo() {
        return cursoTitulo;
    }

    public void setCursoTitulo(String cursoTitulo) {
        this.cursoTitulo = cursoTitulo;
    }
}
