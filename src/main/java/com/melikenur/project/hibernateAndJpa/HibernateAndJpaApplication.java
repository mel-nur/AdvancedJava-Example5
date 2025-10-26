package com.melikenur.project.hibernateAndJpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HibernateAndJpaApplication {

	// Uygulamanın giriş (entry) noktası.
	// Spring Boot uygulamasını başlatır ve gerekli konteyneri oluşturur.
	public static void main(String[] args) {
		// SpringApplication.run -> Spring uygulama konteynerini başlatır
		SpringApplication.run(HibernateAndJpaApplication.class, args);
	}

}
