package com.example.starter;

import com.example.starter.entity.Student;
import com.example.starter.repositories.StudentRepository;
import com.example.starter.repositories.UserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Stream;

@SpringBootApplication
@EnableJpaRepositories (basePackages = "com.example.starter.repositories")
public class StarterApplication {

	public static void main(String[] args) {
		ApplicationContext ctx = SpringApplication.run(StarterApplication.class, args);
		StudentRepository dao = ctx.getBean(StudentRepository.class);
	}
}
