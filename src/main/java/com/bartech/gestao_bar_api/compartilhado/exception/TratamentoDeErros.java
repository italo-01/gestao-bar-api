package com.bartech.gestao_bar_api.compartilhado.exception;

import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;
import java.util.logging.Logger;

@RestControllerAdvice
public class TratamentoDeErros extends ResponseEntityExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(TratamentoDeErros.class);

    @ExceptionHandler(RercusoNaoEncontradoException.class)
        public ProblemDetail tratarNaoEncontrado(RercusoNaoEncontradoException exception){
        ProblemDetail problema problema = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
        problema.setTitle("Recurso não encontrado");
        return problema;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail tratarErroInesperado(Exception exception){
        log.error("Erro inesperado", exception);
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Ocorreu um erro inesperado. tente novamente mais tarde.");
        problema.setTitle("Erro interno");
        return problema;
        )
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException exception , HttpHeaders headers,
            HttpStatusCode status, WebRequest request){

        List<CampoInvalido> campos = exception.getBindingResult().getFieldErrors().stream().
                map(CampoInvalido::new)
                .toList();

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "Um ou mais campos estão inválidos");
        problema.setTitle("Dados inválidos");
        problema.setProperty("campos", campos);
        return ResponseEntity.badRequest().body(problema);
        )
    }

    public record  CampoInvalido(String campo, String mensgaem ){
        public CampoInvalido(FieldError error){
            this(error.getField(), error.getDefaultMessage());
        }
    }

    )



}
