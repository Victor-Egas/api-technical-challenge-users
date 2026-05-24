package com.test.user.jsonplaceholder.service;

import com.test.user.jsonplaceholder.mapper.UserMapper;
import com.test.user.jsonplaceholder.model.api.UserResponse;
import com.test.user.jsonplaceholder.model.entity.UserEntity;
import com.test.user.jsonplaceholder.proxy.ExternalService;
import com.test.user.jsonplaceholder.repository.UserRepository;
import com.test.user.jsonplaceholder.util.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final ExternalService externalService;
    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @Override
    public Mono<List<UserResponse>> findAllUsers() {
        return externalService.getUsers()
                .doOnSuccess(users -> log.info("User call success"))
                .doOnError(error -> log.error("Error calling external service", error))
            .map(userMapper::toEntityList)
            .flatMap(users -> Mono.fromCallable(() -> {

                        List<UserEntity> savedUsers = userRepository.saveAll(users);

                        long totalUsers = userRepository.count();

                        log.info("Users saved successfully. Saved: {}, Total in DB: {}",
                                savedUsers.size(),
                                totalUsers);

                        return savedUsers;
                    })
                    .subscribeOn(Schedulers.boundedElastic()))
                .doOnSuccess(savedUsers -> log.info("Users saved successfully"))
                .doOnError(error -> log.error("Error saving users to database", error))
            .map(userMapper::toResponseList)
            .onErrorResume(error -> {
                    log.error("Error processing users", error);
                return Mono.error(
                        new UserNotFoundException("No users found from external service"));
                })
            .doFinally(signalType -> log.info("Process completed with time : {} ", LocalDateTime.now()));

    }
}
