package com.aceplus;

import org.springframework.boot.SpringApplication;

public class TestAceplusApplication {

	public static void main(String[] args) {
		SpringApplication.from(AceplusApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
