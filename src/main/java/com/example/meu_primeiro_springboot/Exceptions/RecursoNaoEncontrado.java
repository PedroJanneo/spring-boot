package com.example.meu_primeiro_springboot.Exceptions;

public class RecursoNaoEncontrado extends RuntimeException{
        public RecursoNaoEncontrado(String message){
            super(message);

        }
}
