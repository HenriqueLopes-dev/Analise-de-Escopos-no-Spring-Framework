package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProcessadorPagamento {

    @Autowired
    private TokenIdentificador tokenIdentificador;

    public void processarTransacao(String usuario) {
        System.out.println("Usuário: " + usuario + " | Token Utilizado: " + tokenIdentificador.getIdUnico());
    }
}