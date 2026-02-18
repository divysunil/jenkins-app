package com.divya.jenkins;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/v1/jenkins-app")
@SpringBootApplication
public class JenkinsAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(JenkinsAppApplication.class, args);
	}

}
