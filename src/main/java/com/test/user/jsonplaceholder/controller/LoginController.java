package com.test.user.jsonplaceholder.controller;

import com.test.user.jsonplaceholder.model.api.Client;
import com.test.user.jsonplaceholder.service.SecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Collection;

@RestController
@RequiredArgsConstructor
public class LoginController {

    final ReactiveUserDetailsService users;
    final SecurityService securityService;
    final PasswordEncoder encoder;

    @PostMapping("/login")
    public Mono<ResponseEntity<String>> login(@RequestBody Client client) {
        Mono<UserDetails> foundUser = users.findByUsername(client.getName())
                .defaultIfEmpty(new UserDetails() {
                    @Override
                    public Collection<? extends GrantedAuthority> getAuthorities() {
                        return null;
                    }

                    @Override
                    public String getPassword() {
                        return null;
                    }

                    @Override
                    public String getUsername() {
                        return null;
                    }

                    @Override
                    public boolean isAccountNonExpired() {
                        return false;
                    }

                    @Override
                    public boolean isAccountNonLocked() {
                        return false;
                    }

                    @Override
                    public boolean isCredentialsNonExpired() {
                        return false;
                    }

                    @Override
                    public boolean isEnabled() {
                        return false;
                    }
                });

        return foundUser.map(
                u -> {
                    if (u.getUsername() == null) {
                        return ResponseEntity
                                .status(404)
                                .body("User not found");
                    }

                    if (encoder.matches(client.getPassword(), u.getPassword())) {
                        return ResponseEntity.ok(securityService.generate(u.getUsername()));
                    }

                    return ResponseEntity.badRequest().body("Credentials invalid");
                }
        );

    }
}
