package br.com.gestaoalunos.service;

import br.com.gestaoalunos.dto.AlunoRequestDTO;
import br.com.gestaoalunos.dto.AlunoResponseDTO;
import br.com.gestaoalunos.model.Aluno;
import br.com.gestaoalunos.repository.AlunoRepository;
import br.com.gestaoalunos.repository.MatriculaRepository;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final MatriculaRepository matriculaRepository;

    public AlunoService(
            AlunoRepository alunoRepository,
            MatriculaRepository matriculaRepository) {

        this.alunoRepository = alunoRepository;
        this.matriculaRepository = matriculaRepository;
    }

    // Converter entidade para ResponseDTO
    private AlunoResponseDTO converterParaDTO(Aluno aluno) {

        return new AlunoResponseDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getEmail()
        );
    }

    // Cadastrar aluno
    public AlunoResponseDTO cadastrar(AlunoRequestDTO dto) {

        if (alunoRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException(
                    "Este e-mail já está cadastrado");
        }

        Aluno aluno = new Aluno();

        aluno.setNome(dto.getNome());
        aluno.setEmail(dto.getEmail());

        Aluno salvo = alunoRepository.save(aluno);

        return converterParaDTO(salvo);
    }

    // Listar todos os alunos
    @Transactional(readOnly = true)
    public List<AlunoResponseDTO> listarTodos() {

        return alunoRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    // Buscar aluno por ID
    @Transactional(readOnly = true)
    public AlunoResponseDTO buscarPorId(Long id) {

        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Aluno não encontrado com ID: " + id));

        return converterParaDTO(aluno);
    }

    // Atualizar aluno
    public AlunoResponseDTO atualizar(
            Long id, AlunoRequestDTO dto) {

        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Aluno não encontrado com ID: " + id));

        if (alunoRepository.existsByEmailAndIdNot(
                dto.getEmail(), id)) {

            throw new IllegalArgumentException(
                    "Este e-mail já pertence a outro aluno");
        }

        aluno.setNome(dto.getNome());
        aluno.setEmail(dto.getEmail());

        Aluno atualizado = alunoRepository.save(aluno);

        return converterParaDTO(atualizado);
    }

    // Excluir aluno
    public void excluir(Long id) {

        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Aluno não encontrado com ID: " + id));

        if (matriculaRepository.existsByAluno_Id(id)) {
            throw new IllegalStateException(
                    "Não é possível excluir o aluno porque existem matrículas vinculadas");
        }

        alunoRepository.delete(aluno);
    }
}
