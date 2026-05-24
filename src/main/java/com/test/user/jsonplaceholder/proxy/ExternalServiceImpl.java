package com.test.user.jsonplaceholder.proxy;

import com.test.user.jsonplaceholder.model.dto.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ExternalServiceImpl implements ExternalService{

    private final WebClient.Builder webClientBuilder;

    @Override
    public Mono<List<User>> getUsers() {
        log.info("Start call external service with time : {} ", System.currentTimeMillis());
        return webClientBuilder.baseUrl("https://jsonplaceholder.typicode.com")
                .build()
                .get()
                .uri("/users")
                .retrieve()
                .bodyToFlux(User.class)
                .doOnNext(user -> log.info("the object obtained is : {}", user.getId()))
                .collectList();
    }
}
