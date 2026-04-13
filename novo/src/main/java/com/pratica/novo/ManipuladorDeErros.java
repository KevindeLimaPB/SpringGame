package com.pratica.novo;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice //ele captura o erro feio que o spring bosta faz
public class ManipuladorDeErros {
    
    @ExceptionHandler(MethodArgumentNotValidException.class) 
    public ResponseEntity<List<ErroResposta>> tratarValidacao(MethodArgumentNotValidException ex) {
        
        List<ErroResposta> erros = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(err -> new ErroResposta(err.getField(), err.getDefaultMessage()))//O getField é a peneira e pega o campo
            .collect(Collectors.toList()); // Jeito mais seguro de transformar em lista

        return ResponseEntity.badRequest().body(erros);
    }
}