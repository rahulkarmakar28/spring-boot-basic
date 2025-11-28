package com.example.JPAdemo.dtos.profileDtos;


import com.example.JPAdemo.entity.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProfileDto {
    private String bio;
    private String userId;
}
