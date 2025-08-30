package com.microservice.order;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.microservice.order.service.OrderServiceImpl;
import io.grpc.Server;
import io.grpc.ServerBuilder;

@SpringBootApplication
public class OrderServerApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(OrderServerApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Server server = ServerBuilder.forPort(50052).addService(new OrderServiceImpl()).build();
		server.start();
		System.out.println("Order Service started on port 50052");
		server.awaitTermination();
	}

}
