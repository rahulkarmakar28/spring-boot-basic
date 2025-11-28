package com.example.JPAdemo.service;

import com.example.JPAdemo.dtos.userDtos.CreateUserDto;
import com.example.JPAdemo.dtos.userDtos.UserDto;
import com.example.JPAdemo.entity.User;
import com.example.JPAdemo.exception.NotFound;
import com.example.JPAdemo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User findById(String id){
        return userRepository.findById(id).orElseThrow(()->new NotFound("User not found with id: "+id));
    }
    public List<User> findAll(){
        return userRepository.findAll();
    }
    public User createUser(CreateUserDto user){
        User u = new User(user.getUsername(), user.getEmail());
        return userRepository.save(u);
    }
    public User updateUser(UserDto user) {
        User existing = userRepository.findById(user.getId())
                .orElseThrow(() -> new NotFound("User not found"));
        existing.setUsername(user.getUsername());
        existing.setEmail(user.getEmail());

        return userRepository.save(existing);
    }
    public boolean deleteUser(String id){
        User u = userRepository.findById(id).orElseThrow(()->new NotFound("user not found"));
        userRepository.deleteById(id);
        return true;
    }
}
