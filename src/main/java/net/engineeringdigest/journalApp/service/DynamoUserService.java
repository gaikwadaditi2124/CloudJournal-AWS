package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.DynamoUser;
import net.engineeringdigest.journalApp.repository.DynamoUserRepository;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.UUID;

@Service
public class DynamoUserService {

    private final DynamoUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DynamoUserService(
            DynamoUserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register a new user
    public void registerUser(DynamoUser user) {

        user.setUserId(UUID.randomUUID().toString());

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        userRepository.saveUser(user);
    }

    // Find user by ID
    public DynamoUser getUser(String userId) {
        return userRepository.findByUserId(userId);
    }

    // Delete user
    public void deleteUser(String userId) {
        userRepository.deleteUser(userId);
    }
}