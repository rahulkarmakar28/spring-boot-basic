package com.example.JPAdemo.controller;

import com.example.JPAdemo.dtos.profileDtos.CreateProfileDto;
import com.example.JPAdemo.dtos.profileDtos.ProfileDto;
import com.example.JPAdemo.entity.Profile;
import com.example.JPAdemo.service.ProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profile")
public class ProfileController {
    private final ProfileService profileService;
    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @PostMapping
    public ResponseEntity<Profile> createProfile(@RequestBody CreateProfileDto dto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(profileService.createProfile(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profile> getProfileByUserId(@PathVariable("id") String userId){
        return ResponseEntity.ok(profileService.getUserProfile(userId));
    }
    @GetMapping
    public ResponseEntity<List<Profile>> getAllProfile(){
        return ResponseEntity.ok(profileService.getAllProfile());
    }

    @PutMapping
    public ResponseEntity<Profile> updateProfile(@RequestBody ProfileDto dto){
        return ResponseEntity.ok(profileService.updateProfile(dto));
    }
}
