package com.HGApp.homeapplication.domain.ports.out;

import com.HGApp.homeapplication.domain.model.User;
import com.HGApp.homeapplication.infrastructure.adapters.out.persistence.UserEntity; // أضف هذا الـ Import
import java.util.Optional;
import java.util.UUID;

public interface UserOutputPort {
    User saveUser(UserEntity userEntity);

    Optional<User> findById(UUID id);
}