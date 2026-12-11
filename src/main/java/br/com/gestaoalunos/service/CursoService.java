package br.com.gestaoalunos.service;

import br.com.gestaoalunos.dto.CursoRequestDTO;
import br.com.gestaoalunos.dto.CursoResponseDTO;
import br.com.gestaoalunos.model.Curso;
import br.com.gestaoalunos.repository.CursoRepository;
import br.com.gestaoalunos.repository.MatriculaRepository;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CursoService {

    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;

    public CursoService(
            CursoRepository cursoRepository,
            MatriculaRepository matriculaRepository) {

        this.cursoRepository = cursoRepository;
        this.matriculaRepository = matriculaRepository;
    }

    // Converter entidade para ResponseDTO
    private CursoResponseDTO converterParaDTO(Curso curso) {

        return new CursoResponseDTO(
                curso.getId(),
                curso.getTitulo(),
                curso.getCargaHoraria(),
                curso.getAtivo()
        );
    }

    // Cadastrar curso
    public CursoResponseDTO cadastrar(CursoRequestDTO dto) {

        Curso curso = new Curso();

        curso.setTitulo(dto.getTitulo());
        curso.setCargaHoraria(dto.getCargaHoraria());
        curso.setAtivo(dto.getAtivo());

        Curso salvo = cursoRepository.save(curso);

        return converterParaDTO(salvo);
    }

    // Listar todos os cursos
    @Transactional(readOnly = true)
    public List<CursoResponseDTO> listarTodos() {

        return cursoRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    // Buscar curso por ID
    @Transactional(readOnly = true)
    public CursoResponseDTO buscarPorId(Long id) {

        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Curso não encontrado com ID: " + id));

        return converterParaDTO(curso);
    }

    // Atualizar curso
    public CursoResponseDTO atualizar(
            Long id, CursoRequestDTO dto) {

        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Curso não encontrado com ID: " + id));

        curso.setTitulo(dto.getTitulo());
        curso.setCargaHoraria(dto.getCargaHoraria());
        curso.setAtivo(dto.getAtivo());

        Curso atualizado = cursoRepository.save(curso);

        return converterParaDTO(atualizado);
    }

    // Excluir curso
    public void excluir(Long id) {

        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Curso não encontrado com ID: " + id));

        if (matriculaRepository.existsByCurso_Id(id)) {
            throw new IllegalStateException(
                    "Não é possível excluir o curso porque existem matrículas vinculadas");
        }

        cursoRepository.delete(curso);
    }
}
