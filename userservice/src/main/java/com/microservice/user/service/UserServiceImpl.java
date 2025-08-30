package com.microservice.user.service;

import org.springframework.stereotype.Service;
import com.microservice.proto.user.UserRequest;
import com.microservice.proto.user.UserResponse;
import com.microservice.proto.user.UserServiceGrpc;

import io.grpc.stub.StreamObserver;

@Service
public class UserServiceImpl extends UserServiceGrpc.UserServiceImplBase {
	@Override
	public void getUserById(UserRequest userRequest, StreamObserver<UserResponse> responseObserver) {
		UserResponse response = UserResponse.newBuilder().setId(userRequest.getId()).setName("Name User").build();
		responseObserver.onNext(response);
		responseObserver.onCompleted();
	}
}
