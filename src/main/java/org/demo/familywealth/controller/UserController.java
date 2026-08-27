package org.demo.familywealth.controller;

import lombok.RequiredArgsConstructor;
import org.demo.familywealth.entity.User;
import org.demo.familywealth.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    private final UserRepository userRepository;

    /**
     * Get All Users
     */


    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {

        return ResponseEntity.ok(
                userRepository.findAll()
        );
    }

    /**
     * Get User By ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(
            @PathVariable String id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return ResponseEntity.ok(user);
    }

    /**
     * Get User By Email
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<User> getUserByEmail(
            @PathVariable String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return ResponseEntity.ok(user);
    }

    /**
     * Search User By Name
     */
    @GetMapping("/name/{name}")
    public ResponseEntity<List<User>> getUserByName(
            @PathVariable String name) {

        return ResponseEntity.ok(
                userRepository.findByFullNameContainingIgnoreCase(name)
        );
    }
}