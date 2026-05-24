package com.test.user.jsonplaceholder.controller;

import com.test.user.jsonplaceholder.model.api.UserResponse;
import com.test.user.jsonplaceholder.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/placeholder")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @Operation(
            summary = "Obtener usuarios",
            description = "Consume servicio externo y guarda usuarios en H2"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Usuarios obtenidos correctamente"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Usuarios no encontrados"
    )
    @GetMapping(
            value = "/users",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Mono<ResponseEntity<List<UserResponse>>> findAllUsers() {
        return service.findAllUsers()
                .map(ResponseEntity::ok);
    }
}
