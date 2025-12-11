package com.example.medpoint.MedPoint;

import org.springframework.boot.SpringApplication;

public class TestMedPointApplication {

	public static void main(String[] args) {
		SpringApplication.from(MedPointApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
