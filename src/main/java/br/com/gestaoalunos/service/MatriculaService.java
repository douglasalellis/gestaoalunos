package br.com.gestaoalunos.service;

import br.com.gestaoalunos.dto.MatriculaRequestDTO;
import br.com.gestaoalunos.dto.MatriculaResponseDTO;

import br.com.gestaoalunos.model.Aluno;
import br.com.gestaoalunos.model.Curso;
import br.com.gestaoalunos.model.Matricula;

import br.com.gestaoalunos.repository.AlunoRepository;
import br.com.gestaoalunos.repository.CursoRepository;
import br.com.gestaoalunos.repository.MatriculaRepository;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;

    public MatriculaService(
            MatriculaRepository matriculaRepository,
            AlunoRepository alunoRepository,
            CursoRepository cursoRepository) {

        this.matriculaRepository = matriculaRepository;
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
    }

    // Converter entidade para ResponseDTO
    private MatriculaResponseDTO converterParaDTO(
            Matricula matricula) {

        return new MatriculaResponseDTO(
                matricula.getId(),
                matricula.getDataMatricula(),
                matricula.getAluno().getId(),
                matricula.getAluno().getNome(),
                matricula.getCurso().getId(),
                matricula.getCurso().getTitulo()
        );
    }

    // Cadastrar matrícula
    public MatriculaResponseDTO cadastrar(
            MatriculaRequestDTO dto) {

        // Buscar aluno
        Aluno aluno = alunoRepository.findById(dto.getAlunoId())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Aluno não encontrado com ID: "
                                        + dto.getAlunoId()));

        // Buscar curso
        Curso curso = cursoRepository.findById(dto.getCursoId())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Curso não encontrado com ID: "
                                        + dto.getCursoId()));

        // Verificar matrícula duplicada
        if (matriculaRepository.existsByAluno_IdAndCurso_Id(
                dto.getAlunoId(), dto.getCursoId())) {

            throw new IllegalArgumentException(
                    "Este aluno já está matriculado neste curso");
        }

        // Criar matrícula
        Matricula matricula = new Matricula();

        matricula.setDataMatricula(dto.getDataMatricula());
        matricula.setAluno(aluno);
        matricula.setCurso(curso);

        // Salvar no banco
        Matricula salva = matriculaRepository.save(matricula);

        return converterParaDTO(salva);
    }

    // Listar todas as matrículas
    @Transactional(readOnly = true)
    public List<MatriculaResponseDTO> listarTodas() {

        return matriculaRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    // Buscar matrícula por ID
    @Transactional(readOnly = true)
    public MatriculaResponseDTO buscarPorId(Long id) {

        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Matrícula não encontrada com ID: " + id));

        return converterParaDTO(matricula);
    }

    // Atualizar matrícula
    public MatriculaResponseDTO atualizar(
            Long id, MatriculaRequestDTO dto) {

        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Matrícula não encontrada com ID: " + id));

        Aluno aluno = alunoRepository.findById(dto.getAlunoId())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Aluno não encontrado com ID: "
                                        + dto.getAlunoId()));

        Curso curso = cursoRepository.findById(dto.getCursoId())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Curso não encontrado com ID: "
                                        + dto.getCursoId()));

        // Verificar se já existe outra matrícula igual
        if (matriculaRepository.existsByAluno_IdAndCurso_IdAndIdNot(
                dto.getAlunoId(), dto.getCursoId(), id)) {

            throw new IllegalArgumentException(
                    "Este aluno já está matriculado neste curso");
        }

        matricula.setDataMatricula(dto.getDataMatricula());
        matricula.setAluno(aluno);
        matricula.setCurso(curso);

        Matricula atualizada = matriculaRepository.save(matricula);

        return converterParaDTO(atualizada);
    }

    // Excluir matrícula
    public void excluir(Long id) {

        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Matrícula não encontrada com ID: " + id));

        matriculaRepository.delete(matricula);
    }
}
