package com.test.user.jsonplaceholder.service;

import com.test.user.jsonplaceholder.model.api.UserResponse;
import reactor.core.publisher.Mono;

import java.util.List;

public interface UserService {

    Mono<List<UserResponse>> findAllUsers();

}
