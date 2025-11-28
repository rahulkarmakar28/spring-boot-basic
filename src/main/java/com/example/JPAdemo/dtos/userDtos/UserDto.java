package com.example.JPAdemo.dtos.userDtos;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;


@Getter
@Setter
public class UserDto {
    private String id;
    private String username;
    private String email;
}
