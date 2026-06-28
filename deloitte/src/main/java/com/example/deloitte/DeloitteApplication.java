package com.example.deloitte;

import com.example.deloitte.model.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DeloitteApplication {

	public static void main(String[] args) {
		User u = new User();
		SpringApplication.run(DeloitteApplication.class, args);
	}

}
