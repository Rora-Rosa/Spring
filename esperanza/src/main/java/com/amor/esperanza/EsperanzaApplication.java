package com.amor.esperanza;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class EsperanzaApplication {

	public static void main(String[] args) {
		SpringApplication.run(EsperanzaApplication.class, args);
	}

	@GetMapping
	public String helloWorld() {
		return "Hello World spring Boot";
	}



}
