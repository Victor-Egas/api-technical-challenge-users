package com.test.user.jsonplaceholder.repository;

import com.test.user.jsonplaceholder.model.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
