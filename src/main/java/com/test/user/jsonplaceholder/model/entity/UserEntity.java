package com.test.user.jsonplaceholder.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    private Long id;

    private String name;

    @Column(name = "username")
    private String userName;

    private String email;

    private String phone;

    private String website;
}
