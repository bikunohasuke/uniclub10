package com.example.uniclub10.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity(name = "users")
public class Users {

    @Id
    private String id;
    private String email;
    private String password;
    private LocalDateTime createdDate;
    private LocalDateTime updateDate;

}
