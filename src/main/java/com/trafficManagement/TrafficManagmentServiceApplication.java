package com.trafficManagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TrafficManagmentServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrafficManagmentServiceApplication.class, args);
	}

}
