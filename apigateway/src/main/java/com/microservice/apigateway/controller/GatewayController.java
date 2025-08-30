package com.microservice.apigateway.controller;

import com.microservice.proto.order.OrderServiceGrpc;
import com.microservice.proto.order.OrderProto.*;
import com.microservice.proto.order.OrderRequest;
import com.microservice.proto.order.OrderResponse;
import com.microservice.proto.user.UserServiceGrpc;
import com.microservice.proto.user.UserProto.*;
import com.microservice.proto.user.UserRequest;
import com.microservice.proto.user.UserResponse;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class GatewayController {

    @GetMapping("/{id}")
    public String getOrderDetails(@PathVariable int id) {
        ManagedChannel orderChannel = ManagedChannelBuilder.forAddress("localhost", 50054)
                .usePlaintext()
                .build();
        OrderServiceGrpc.OrderServiceBlockingStub orderStub = OrderServiceGrpc.newBlockingStub(orderChannel);
        OrderResponse order = orderStub.getOrderById(OrderRequest.newBuilder().setId(id).build());

        ManagedChannel userChannel = ManagedChannelBuilder.forAddress("localhost", 50055)
                .usePlaintext()
                .build();
        UserServiceGrpc.UserServiceBlockingStub userStub = UserServiceGrpc.newBlockingStub(userChannel);
        UserResponse user = userStub.getUserById(UserRequest.newBuilder().setId(order.getUserId()).build());

        return "Order: " + order.getDescription() + ", User: " + user.getName();
    }
}
