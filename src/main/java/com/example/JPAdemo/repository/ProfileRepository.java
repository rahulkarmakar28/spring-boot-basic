package com.example.JPAdemo.repository;

import com.example.JPAdemo.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile, String> {
    Optional<Profile> getProfileByUserId(String userId);
}
