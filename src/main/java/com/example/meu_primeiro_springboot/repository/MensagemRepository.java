package com.example.meu_primeiro_springboot.repository;

import org.springframework.stereotype.Repository;

@Repository // anotação falando que é um repository
public class MensagemRepository {

    public String obterMensagem() {
        return "Olá do repositorio";
    }

}
