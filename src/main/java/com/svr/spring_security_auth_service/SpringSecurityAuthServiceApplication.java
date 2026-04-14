package com.svr.spring_security_auth_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringSecurityAuthServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityAuthServiceApplication.class, args);
		// System.out.println(new BCryptPasswordEncoder().encode("1234"));
	}

}
