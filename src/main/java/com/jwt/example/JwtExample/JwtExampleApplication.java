package com.jwt.example.JwtExample;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JwtExampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(JwtExampleApplication.class, args);
	}


//	@Bean
//	public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
//		return args -> {
//			System.out.println("----- List of Beans in ApplicationContext -----");
//
//			String[] beanNames = ctx.getBeanDefinitionNames();
//			for (String beanName : beanNames) {
//				System.out.println(beanName);
//			}
//		};
//	}
}