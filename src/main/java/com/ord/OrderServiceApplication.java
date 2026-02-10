package com.ord;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class OrderServiceApplication {
	
	@Autowired
	private Environment env;

	@PostConstruct
	public void printKafkaConfig() {
	    System.out.println("Kafka bootstrap servers: " + env.getProperty("spring.kafka.bootstrap-servers"));
	}


	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class, args);
	}

}
