package com.example.uniclub10;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class Uniclub10Application {

	public static void main(String[] args) {
		SpringApplication.run(Uniclub10Application.class, args);
	}

}
