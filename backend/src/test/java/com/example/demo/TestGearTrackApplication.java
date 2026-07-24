package com.example.demo;

import org.springframework.boot.SpringApplication;

public class TestGearTrackApplication {

	public static void main(String[] args) {
		SpringApplication.from(GearTrackApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
