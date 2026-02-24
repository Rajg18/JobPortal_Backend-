package com.backendEmail.minorproj2;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User , Long> {

    Optional<User> findByEmail(String email);
    Optional<User> findByVerificationToken(String token);

}
