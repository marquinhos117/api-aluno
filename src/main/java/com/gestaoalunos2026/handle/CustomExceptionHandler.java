package com.gestaoalunos2026.handle;

import com.gestaoalunos2026.exceptions.AcessoNaoAutorizadoException;
import com.gestaoalunos2026.exceptions.ExceptionResponse;
import com.gestaoalunos2026.exceptions.RequisicaoInvalidaException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;

//handler global que intercepta todas as excecoes da aplicacao em um unico lugar
@ControllerAdvice
@RestController
public class CustomExceptionHandler extends ResponseEntityExceptionHandler {

    //trata qualquer excecao generica nao prevista - retorna 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleGenericException(Exception ex, WebRequest request) {
        ExceptionResponse resposta = new ExceptionResponse(
                new Date(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(resposta, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    //trata requisicao invalida - retorna 400
    @ExceptionHandler(RequisicaoInvalidaException.class)
    public ResponseEntity<ExceptionResponse> handleRequisicaoInvalida(RequisicaoInvalidaException ex, WebRequest request) {
        ExceptionResponse resposta = new ExceptionResponse(
                new Date(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(resposta, HttpStatus.BAD_REQUEST);
    }

    //trata acesso nao autorizado - retorna 401
    @ExceptionHandler(AcessoNaoAutorizadoException.class)
    public ResponseEntity<ExceptionResponse> handleAcessoNaoAutorizado(AcessoNaoAutorizadoException ex, WebRequest request) {
        ExceptionResponse resposta = new ExceptionResponse(
                new Date(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(resposta, HttpStatus.UNAUTHORIZED);
    }
}
