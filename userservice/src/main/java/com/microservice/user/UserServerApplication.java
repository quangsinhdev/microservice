package com.microservice.user;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.microservice.user.service.UserServiceImpl;

import io.grpc.Server;
import io.grpc.ServerBuilder;

@SpringBootApplication
public class UserServerApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(UserServerApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Server server = ServerBuilder.forPort(50053).addService(new UserServiceImpl()).build();
		server.start();
		System.out.println("User Service started on port 50055");
		server.awaitTermination();
	}

}
