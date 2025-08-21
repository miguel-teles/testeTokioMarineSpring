package io.github.miguelteles.testeTokioMarine.controller;

import io.github.miguelteles.testeTokioMarine.domain.dto.ErroCampoDTO;
import io.github.miguelteles.testeTokioMarine.domain.dto.ErroRespostaDTO;
import io.github.miguelteles.testeTokioMarine.exceptions.ContaInvalidaException;
import io.github.miguelteles.testeTokioMarine.exceptions.LoginException;
import io.github.miguelteles.testeTokioMarine.exceptions.TransferenciaInvalidaException;
import io.github.miguelteles.testeTokioMarine.exceptions.UsuarioNaoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroRespostaDTO handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        List<ErroCampoDTO> erroCampos = e.getFieldErrors().stream()
                .map(fe -> new ErroCampoDTO(fe.getField(), fe.getDefaultMessage()))
                .collect(Collectors.toList());

        return new ErroRespostaDTO(HttpStatus.BAD_REQUEST.value(),
                "Erro de validação",
                erroCampos);
    }

    @ExceptionHandler(ContaInvalidaException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroRespostaDTO handleContaInvalidaException(ContaInvalidaException e) {
        return new ErroRespostaDTO(HttpStatus.BAD_REQUEST.value(),
                e.getMessage());
    }

    @ExceptionHandler(TransferenciaInvalidaException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroRespostaDTO handleTransferenciaInvalidaException(TransferenciaInvalidaException e) {
        return new ErroRespostaDTO(HttpStatus.BAD_REQUEST.value(),
                e.getMessage());
    }

    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroRespostaDTO handleUsuarioNaoEncontradoException(UsuarioNaoEncontradoException e) {
        return new ErroRespostaDTO(HttpStatus.BAD_REQUEST.value(),
                e.getMessage());
    }

    @ExceptionHandler(BadCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErroRespostaDTO handleLoginException(BadCredentialsException ex) {
        return new ErroRespostaDTO(HttpStatus.UNAUTHORIZED.value(),
                "Usuário e/ou senha incorreto(s)",
                null);
    }

    @ExceptionHandler(LoginException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErroRespostaDTO handleLoginException(LoginException ex) {
        return new ErroRespostaDTO(HttpStatus.UNAUTHORIZED.value(),
                ex.getMessage(),
                null);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErroRespostaDTO handleException(Exception e) {
        return new ErroRespostaDTO(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Erro interno: " + e.getMessage());
    }

}
