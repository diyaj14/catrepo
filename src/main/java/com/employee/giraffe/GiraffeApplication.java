package com.employee.giraffe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.Clock;

@SpringBootApplication


public class GiraffeApplication {
	@Bean
	public Clock clock(){
		return Clock.systemDefaultZone();
	}

	public static void main(String[] args) {

		SpringApplication.run(GiraffeApplication.class, args);

	}


}
