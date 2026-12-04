package com.bartech.gestao_bar_api.compartilhado.exception;

public class RercusoNaoEncontradoException extends RuntimeException{
    public RercusoNaoEncontradoException(String mensagem){
        super(mensagem);
    }
}
