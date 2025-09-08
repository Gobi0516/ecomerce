package com.basic.crud.controller;

import com.basic.crud.entity.User;
import com.basic.crud.repo.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository userRepo;

    public UserController(UserRepository userRepo){ this.userRepo = userRepo; }

    @GetMapping("/me")
    public ResponseEntity<User> getMyProfile(Principal principal){
        return userRepo.findById(principal.getName())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user, Principal principal){
        user.setUsername(principal.getName());
        User saved = userRepo.save(user);
        return ResponseEntity.ok(saved);
    }
}
