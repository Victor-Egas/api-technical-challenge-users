package com.test.user.jsonplaceholder.service;

import com.test.user.jsonplaceholder.mapper.UserMapper;
import com.test.user.jsonplaceholder.model.api.UserResponse;
import com.test.user.jsonplaceholder.model.dto.User;
import com.test.user.jsonplaceholder.model.entity.UserEntity;
import com.test.user.jsonplaceholder.proxy.ExternalService;
import com.test.user.jsonplaceholder.repository.UserRepository;
import com.test.user.jsonplaceholder.util.UserNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private ExternalService externalService;

    @Mock
    private UserMapper userMapper;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl service;

    private User user;
    private UserEntity entity;
    private UserResponse response;

    @BeforeEach
    void setUp() {

        user = new User(
                1L,
                "Victor",
                "victor01",
                "victor@test.com",
                null,
                "999999999",
                "test.com",
                null
        );

        entity = new UserEntity();
        entity.setName("Victor");

        response = new UserResponse();
    }

    @Test
    void shouldReturnUsersSuccessfully() {

        List<User> users = List.of(user);

        List<UserEntity> entities = List.of(entity);

        List<UserResponse> responses = List.of(response);

        when(externalService.getUsers())
                .thenReturn(Mono.just(users));

        when(userMapper.toEntityList(users)).thenReturn(entities);

        when(userRepository.saveAll(entities)).thenReturn(entities);

        when(userMapper.toResponseList(entities)).thenReturn(responses);

        StepVerifier.create(service.findAllUsers())
                .expectNext(responses)
                .verifyComplete();

        verify(externalService).getUsers();

        verify(userRepository).saveAll(entities);
    }

    @Test
    void shouldReturnCustomExceptionWhenDatabaseFails() {

        List<User> users = List.of(user);

        List<UserEntity> entities = List.of(entity);

        when(externalService.getUsers())
                .thenReturn(Mono.just(users));

        when(userMapper.toEntityList(users))
                .thenReturn(entities);

        when(userRepository.saveAll(anyList()))
                .thenThrow(new RuntimeException("Database error"));

        StepVerifier.create(service.findAllUsers())
                .expectErrorMatches(error ->
                        error instanceof UserNotFoundException
                                        && error.getMessage().equals("No users found from external service")
                )
                .verify();
    }

}