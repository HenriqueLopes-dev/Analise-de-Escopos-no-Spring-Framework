package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		var contexto = SpringApplication.run(DemoApplication.class, args);
		ProcessadorPagamento processadorPagamento = contexto.getBean(ProcessadorPagamento.class);
		processadorPagamento.processarTransacao("pedro");
		processadorPagamento.processarTransacao("joao");
	}

}
