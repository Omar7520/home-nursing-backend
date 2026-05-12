package com.HGApp.homeapplication.domain.ports.in;

import com.HGApp.homeapplication.domain.model.User;

import java.util.UUID;

public interface CreateUserUseCase {
    // هذا العقد يحدد عملية تسجيل مستخدم جديد في تطبيق التمريض
    User registerUser(User user);
    User updateUser(UUID id, User userDetails);
}