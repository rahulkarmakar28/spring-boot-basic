package com.example.JPAdemo.dtos.postDtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PostDto {
    private String id;
    private String description;
    private List<String> tags;
}
