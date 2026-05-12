package com.HGApp.homeapplication.domain.model;
import java.util.UUID;




    /**
     * هذا هو الـ Domain Model الأساسي للمستخدمين.
     */
    public record User(
            UUID id,
            String fullName,
            String email,
            String phoneNumber,
            String userRole,
            String birthDate,
            String nationality,
            String address,
            String bloodType,
            String diseaseType
    ) {}