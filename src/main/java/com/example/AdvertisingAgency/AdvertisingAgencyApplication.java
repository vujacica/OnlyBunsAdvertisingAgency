package com.example.AdvertisingAgency;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;

@SpringBootApplication
public class AdvertisingAgencyApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdvertisingAgencyApplication.class, args);
	}


}