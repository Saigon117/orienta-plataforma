package cl.orienta.backend;

import org.springframework.boot.SpringApplication;

public class TestOrientaBackendApplication {

	public static void main(String[] args) {
		SpringApplication.from(OrientaBackendApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
