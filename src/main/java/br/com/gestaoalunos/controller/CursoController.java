package br.com.gestaoalunos.controller;

import br.com.gestaoalunos.dto.CursoRequestDTO;
import br.com.gestaoalunos.dto.CursoResponseDTO;
import br.com.gestaoalunos.service.CursoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
@Tag(
        name = "Cursos",
        description = "Operações para gerenciamento de cursos"
)
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    // POST - Cadastrar curso
    @Operation(summary = "Cadastrar um curso")
    @PostMapping
    public ResponseEntity<CursoResponseDTO> cadastrar(
            @Valid @RequestBody CursoRequestDTO dto) {

        CursoResponseDTO resposta = cursoService.cadastrar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(resposta);
    }

    // GET - Listar todos os cursos
    @Operation(summary = "Listar todos os cursos")
    @GetMapping
    public ResponseEntity<List<CursoResponseDTO>> listarTodos() {

        return ResponseEntity.ok(cursoService.listarTodos());
    }

    // GET - Buscar curso por ID
    @Operation(summary = "Buscar curso por ID")
    @GetMapping("/{id}")
    public ResponseEntity<CursoResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(cursoService.buscarPorId(id));
    }

    // PUT - Atualizar curso
    @Operation(summary = "Atualizar curso")
    @PutMapping("/{id}")
    public ResponseEntity<CursoResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody CursoRequestDTO dto) {

        CursoResponseDTO resposta = cursoService.atualizar(id, dto);

        return ResponseEntity.ok(resposta);
    }

    // DELETE - Excluir curso
    @Operation(summary = "Excluir curso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id) {

        cursoService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
