package com.test.user.jsonplaceholder.mapper;

import com.test.user.jsonplaceholder.model.api.UserResponse;
import com.test.user.jsonplaceholder.model.dto.User;
import com.test.user.jsonplaceholder.model.entity.UserEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserEntity toEntity(User user);

    List<UserEntity> toEntityList(List<User> users);

    UserResponse toResponse(UserEntity entity);

    List<UserResponse> toResponseList(List<UserEntity> entities);
}
