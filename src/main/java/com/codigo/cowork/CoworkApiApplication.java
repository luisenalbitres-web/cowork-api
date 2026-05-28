package com.codigo.cowork;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@SpringBootApplication
@RestController // Añadido aquí para resolver el endpoint /api/info rápido
public class CoworkApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoworkApiApplication.class, args);
	}

	@GetMapping("/api/info")
	public Map<String, String> getInfo() {
		return Map.of(
				"app", "CoworkLima API",
				"version", "1.0.0",
				"autor", "Luis Albitres Melendez"
		);
	}
}
