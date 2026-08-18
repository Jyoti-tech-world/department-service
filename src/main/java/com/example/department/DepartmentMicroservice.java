package com.example.department;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class DepartmentMicroservice {

	public static void main(String[] args) {
		SpringApplication.run(DepartmentMicroservice.class, args);
	}

}
