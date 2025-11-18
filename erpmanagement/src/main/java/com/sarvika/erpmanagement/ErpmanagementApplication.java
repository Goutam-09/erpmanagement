package com.sarvika.erpmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@SpringBootApplication
@EnableWebSecurity
public class ErpmanagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(ErpmanagementApplication.class, args);
	}

}
