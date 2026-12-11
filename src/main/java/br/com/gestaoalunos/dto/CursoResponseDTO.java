package br.com.gestaoalunos.dto;

public class CursoResponseDTO {

    private Long id;
    private String titulo;
    private Integer cargaHoraria;
    private Boolean ativo;

    // Construtor vazio
    public CursoResponseDTO() {
    }

    // Construtor completo
    public CursoResponseDTO(Long id, String titulo,
                            Integer cargaHoraria, Boolean ativo) {
        this.id = id;
        this.titulo = titulo;
        this.cargaHoraria = cargaHoraria;
        this.ativo = ativo;
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(Integer cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
}
