package com.churn.discovery_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Service Registry (Netflix Eureka Server).
 * All other microservices register here so they can find each other by name.
 */
@SpringBootApplication
@EnableEurekaServer // Turns this Spring Boot app into a Eureka Discovery Server
public class DiscoveryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DiscoveryServiceApplication.class, args);
	}
}