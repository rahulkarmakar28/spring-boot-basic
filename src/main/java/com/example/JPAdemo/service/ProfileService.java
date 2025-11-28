package com.example.JPAdemo.service;

import com.example.JPAdemo.dtos.profileDtos.CreateProfileDto;
import com.example.JPAdemo.dtos.profileDtos.ProfileDto;
import com.example.JPAdemo.entity.Profile;
import com.example.JPAdemo.entity.User;
import com.example.JPAdemo.exception.NotFound;
import com.example.JPAdemo.repository.ProfileRepository;
import com.example.JPAdemo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileService {
    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;

    public ProfileService(ProfileRepository profileRepository, UserRepository userRepository) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    public Profile createProfile(CreateProfileDto dto){
        User u = userRepository
                .findById(dto.getUserId())
                .orElseThrow(()->new NotFound("User not found with id:"+dto.getUserId()));
        Profile pr = new Profile();
        pr.setBio(dto.getBio());
        pr.setUser(u);

        return profileRepository.save(pr);
    }
    public Profile getUserProfile(String userId){
        return profileRepository
                .getProfileByUserId(userId)
                .orElseThrow(()->new NotFound("Profile not found with UserId: "+userId));
    }
    public List<Profile> getAllProfile(){
        return profileRepository.findAll();
    }
    public Profile updateProfile(ProfileDto dto){
        Profile pr = profileRepository
                .findById(dto.getId())
                .orElseThrow(()->new NotFound("Profile not found with ProfileId: "+dto.getId()));
        pr.setBio(dto.getBio());

        return profileRepository.save(pr);
    }
}
