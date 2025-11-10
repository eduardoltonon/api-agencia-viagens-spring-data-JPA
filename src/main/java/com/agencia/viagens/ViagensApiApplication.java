package com.agencia.viagens;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ViagensApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ViagensApiApplication.class, args);
        System.out.println("\n=================================");
        System.out.println("API de Viagens está rodando!");
        System.out.println("Acesse: http://localhost:8080/api/destinos");
        System.out.println("=================================\n");
    }
}