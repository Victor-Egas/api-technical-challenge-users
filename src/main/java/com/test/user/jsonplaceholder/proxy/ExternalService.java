package com.test.user.jsonplaceholder.proxy;

import com.test.user.jsonplaceholder.model.dto.User;
import reactor.core.publisher.Mono;

import java.util.List;

public interface ExternalService {

    Mono<List<User>> getUsers();
}
