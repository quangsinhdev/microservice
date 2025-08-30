package com.microservice.order.service;

import org.springframework.stereotype.Service;
import com.microservice.proto.order.OrderProto;
import com.microservice.proto.order.OrderRequest;
import com.microservice.proto.order.OrderResponse;
import com.microservice.proto.order.OrderServiceGrpc.OrderServiceImplBase;

import io.grpc.stub.StreamObserver;

@Service
public class OrderServiceImpl extends OrderServiceImplBase {
	@Override
	public void getOrderById(OrderRequest request, StreamObserver<OrderResponse> responseObserver) {
		OrderResponse response = OrderResponse.newBuilder().setId(request.getId())
				.setDescription("Order " + request.getId()).setUserId(1)
				.build();
		responseObserver.onNext(response);
		responseObserver.onCompleted();
	}
}
