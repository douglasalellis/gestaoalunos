package br.com.gestaoalunos.exception;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Criar uma resposta padronizada
    private ApiErrorResponse criarResposta(
            HttpStatus status,
            String erro,
            String mensagem,
            Map<String, String> campos) {

        return new ApiErrorResponse(
                LocalDateTime.now(),
                status.value(),
                erro,
                mensagem,
                campos
        );
    }

    // 1. Erros de validação dos DTOs
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> tratarErroValidacao(
            MethodArgumentNotValidException ex) {

        Map<String, String> campos = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(erro -> {

            campos.put(
                    erro.getField(),
                    erro.getDefaultMessage()
            );
        });

        ApiErrorResponse resposta = criarResposta(
                HttpStatus.BAD_REQUEST,
                "Erro de validação",
                "Verifique os campos informados",
                campos
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }

    // 2. Recurso não encontrado
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> tratarNaoEncontrado(
            EntityNotFoundException ex) {

        ApiErrorResponse resposta = criarResposta(
                HttpStatus.NOT_FOUND,
                "Recurso não encontrado",
                ex.getMessage(),
                null
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(resposta);
    }

    // 3. Dados duplicados ou argumentos inválidos
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiErrorResponse> tratarArgumentoInvalido(
            IllegalArgumentException ex) {

        ApiErrorResponse resposta = criarResposta(
                HttpStatus.BAD_REQUEST,
                "Requisição inválida",
                ex.getMessage(),
                null
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }

    // 4. Operação não permitida pelas regras do sistema
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiErrorResponse> tratarEstadoInvalido(
            IllegalStateException ex) {

        ApiErrorResponse resposta = criarResposta(
                HttpStatus.CONFLICT,
                "Conflito de operação",
                ex.getMessage(),
                null
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(resposta);
    }

    // 5. JSON inválido ou malformado
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErrorResponse> tratarJsonInvalido(
            HttpMessageNotReadableException ex) {

        ApiErrorResponse resposta = criarResposta(
                HttpStatus.BAD_REQUEST,
                "JSON inválido",
                "Verifique o formato dos dados enviados",
                null
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }

    // 6. Qualquer outro erro inesperado
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> tratarErroGeral(
            Exception ex) {

        ApiErrorResponse resposta = criarResposta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Erro interno",
                "Ocorreu um erro inesperado. Tente novamente mais tarde.",
                null
        );

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(resposta);
    }
}
