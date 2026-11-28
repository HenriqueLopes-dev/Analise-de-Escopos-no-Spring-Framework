package com.example.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope(value = "prototype"
    // Remova o comentario da linha debaixo para corrigir o vazamento de escopo
    //, proxyMode = ScopedProxyMode.TARGET_CLASS
)
public class TokenIdentificador {
    private final String idUnico = UUID.randomUUID().toString();

    public String getIdUnico() {
        return idUnico;
    }
}