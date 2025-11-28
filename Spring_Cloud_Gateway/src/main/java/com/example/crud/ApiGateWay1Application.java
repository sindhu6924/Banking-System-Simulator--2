package com.example.crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication

public class ApiGateWay1Application {

	public static void main(String[] args) {
		SpringApplication.run(ApiGateWay1Application.class, args);
	}

}
