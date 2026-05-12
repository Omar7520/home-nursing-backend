package com.HGApp.homeapplication.application.service;

import com.HGApp.homeapplication.domain.model.User;
import com.HGApp.homeapplication.domain.ports.in.CreateUserUseCase;
import com.HGApp.homeapplication.domain.ports.out.UserOutputPort;
import com.HGApp.homeapplication.infrastructure.adapters.out.persistence.UserEntity;
import com.HGApp.homeapplication.infrastructure.adapters.out.persistence.UserJpaRepository; // تأكد من وجود هذا الـ Import
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService implements CreateUserUseCase {

    private final UserOutputPort userOutputPort;
    private final UserJpaRepository userRepository;

    @Override
    public User registerUser(User user) {
        UserEntity entity = new UserEntity(
                UUID.randomUUID(),
                user.fullName(),
                user.email(),
                user.phoneNumber(),
                user.userRole(),
                user.birthDate(),
                user.nationality(),
                user.address(),
                user.bloodType(),
                user.diseaseType()
        );

        return userOutputPort.saveUser(entity);
    }

    @Override
    public User updateUser(UUID id, User userDetails) {
        UserEntity existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existingUser.setFullName(userDetails.fullName());
        existingUser.setPhoneNumber(userDetails.phoneNumber());
        existingUser.setAddress(userDetails.address());
        existingUser.setBloodType(userDetails.bloodType());
        existingUser.setDiseaseType(userDetails.diseaseType());

        UserEntity updated = userRepository.save(existingUser);

        return new User(
                updated.getId(),
                updated.getFullName(),
                updated.getEmail(),
                updated.getPhoneNumber(),
                updated.getUserRole(),
                updated.getBirthDate(),
                updated.getNationality(),
                updated.getAddress(),
                updated.getBloodType(),
                updated.getDiseaseType()
        );
    }
}