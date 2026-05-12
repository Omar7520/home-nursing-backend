package com.HGApp.homeapplication.infrastructure.adapters.out.persistence;

import com.HGApp.homeapplication.domain.model.User;
import com.HGApp.homeapplication.domain.ports.out.UserOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserOutputPort {

    private final UserJpaRepository userRepository;

    @Override
    public User saveUser(UserEntity entity) {
        UserEntity savedEntity = userRepository.save(entity);

        return new User(
                savedEntity.getId(),
                savedEntity.getFullName(),
                savedEntity.getEmail(),
                savedEntity.getPhoneNumber(),
                savedEntity.getUserRole(),
                savedEntity.getBirthDate(),
                savedEntity.getNationality(),
                savedEntity.getAddress(),
                savedEntity.getBloodType(),
                savedEntity.getDiseaseType()
        );
    }

    @Override
    public Optional<User> findById(UUID id) {
        return userRepository.findById(id)
                .map(entity -> new User(
                        entity.getId(),
                        entity.getFullName(),
                        entity.getEmail(),
                        entity.getPhoneNumber(),
                        entity.getUserRole(),
                        entity.getBirthDate(),
                        entity.getNationality(),
                        entity.getAddress(),
                        entity.getBloodType(),
                        entity.getDiseaseType()
                ));
    }
}