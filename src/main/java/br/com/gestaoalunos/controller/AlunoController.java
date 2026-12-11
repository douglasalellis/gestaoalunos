package br.com.gestaoalunos.controller;

import br.com.gestaoalunos.dto.AlunoRequestDTO;
import br.com.gestaoalunos.dto.AlunoResponseDTO;
import br.com.gestaoalunos.service.AlunoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
@Tag(
        name = "Alunos",
        description = "Operações para gerenciamento de alunos"
)
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    // CADASTRAR ALUNO
    @Operation(summary = "Cadastrar um aluno")
    @PostMapping
    public ResponseEntity<AlunoResponseDTO> cadastrar(
            @Valid @RequestBody AlunoRequestDTO dto) {

        AlunoResponseDTO aluno = alunoService.cadastrar(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(aluno);
    }

    // LISTAR TODOS OS ALUNOS
    @Operation(summary = "Listar todos os alunos")
    @GetMapping
    public ResponseEntity<List<AlunoResponseDTO>> listarTodos() {

        return ResponseEntity.ok(alunoService.listarTodos());
    }

    // BUSCAR ALUNO POR ID
    @Operation(summary = "Buscar aluno por ID")
    @GetMapping("/{id}")
    public ResponseEntity<AlunoResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(alunoService.buscarPorId(id));
    }

    // ATUALIZAR ALUNO
    @Operation(summary = "Atualizar aluno")
    @PutMapping("/{id}")
    public ResponseEntity<AlunoResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody AlunoRequestDTO dto) {

        return ResponseEntity.ok(alunoService.atualizar(id, dto));
    }

    // EXCLUIR ALUNO
    @Operation(summary = "Excluir aluno")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        alunoService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
