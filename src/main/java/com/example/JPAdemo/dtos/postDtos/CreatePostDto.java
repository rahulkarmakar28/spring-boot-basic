package com.example.JPAdemo.dtos.postDtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreatePostDto {
    private String description;
    private String userId;
    private List<String> tags;
}
