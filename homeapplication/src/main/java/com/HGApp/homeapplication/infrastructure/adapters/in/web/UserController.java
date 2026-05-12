package com.HGApp.homeapplication.infrastructure.adapters.in.web;

import com.HGApp.homeapplication.domain.model.User;
import com.HGApp.homeapplication.domain.ports.in.CreateUserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {
    private final CreateUserUseCase createUserUseCase;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return createUserUseCase.registerUser(user);
    }
    @PutMapping("/{id}")
    public User updateProfile(@PathVariable UUID id, @RequestBody User userDetails) {
        return createUserUseCase.updateUser(id, userDetails);
    }
}