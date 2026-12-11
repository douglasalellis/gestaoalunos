package br.com.gestaoalunos.controller;

import br.com.gestaoalunos.dto.MatriculaRequestDTO;
import br.com.gestaoalunos.dto.MatriculaResponseDTO;
import br.com.gestaoalunos.service.MatriculaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/matriculas")
@Tag(
        name = "Matrículas",
        description = "Operações para gerenciamento de matrículas"
)
public class MatriculaController {

    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    // POST - Cadastrar matrícula
    @Operation(summary = "Cadastrar uma matrícula")
    @PostMapping
    public ResponseEntity<MatriculaResponseDTO> cadastrar(
            @Valid @RequestBody MatriculaRequestDTO dto) {

        MatriculaResponseDTO resposta = matriculaService.cadastrar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(resposta);
    }

    // GET - Listar todas as matrículas
    @Operation(summary = "Listar todas as matrículas")
    @GetMapping
    public ResponseEntity<List<MatriculaResponseDTO>> listarTodas() {

        return ResponseEntity.ok(matriculaService.listarTodas());
    }

    // GET - Buscar matrícula por ID
    @Operation(summary = "Buscar matrícula por ID")
    @GetMapping("/{id}")
    public ResponseEntity<MatriculaResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(matriculaService.buscarPorId(id));
    }

    // PUT - Atualizar matrícula
    @Operation(summary = "Atualizar matrícula")
    @PutMapping("/{id}")
    public ResponseEntity<MatriculaResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody MatriculaRequestDTO dto) {

        MatriculaResponseDTO resposta =
                matriculaService.atualizar(id, dto);

        return ResponseEntity.ok(resposta);
    }

    // DELETE - Excluir matrícula
    @Operation(summary = "Excluir matrícula")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id) {

        matriculaService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
