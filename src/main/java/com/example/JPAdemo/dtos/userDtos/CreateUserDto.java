    package com.example.JPAdemo.dtos.userDtos;

    import lombok.Getter;
    import lombok.Setter;
    import org.springframework.stereotype.Component;

    @Getter
    @Setter
    public class CreateUserDto {
        private String username;
        private String email;
    }
