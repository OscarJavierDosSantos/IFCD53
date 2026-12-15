package com.concesionario;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ConcesionarioApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConcesionarioApplication.class, args);
	}
	@Bean
    CommandLineRunner mostrarUrl(
            @Value("${server.port:8080}") String puerto) {

        return args -> {
            System.out.println("==================================");
            System.out.println("APLICACIÓN INICIADA CORRECTAMENTE");
            System.out.println("URL: http://localhost:" + puerto);
            System.out.println("CLIENTES: http://localhost:" + puerto + "/api/clientes");
            System.out.println("==================================");
        };
    }
}