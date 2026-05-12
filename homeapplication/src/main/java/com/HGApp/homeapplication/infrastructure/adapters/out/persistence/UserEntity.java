package com.HGApp.homeapplication.infrastructure.adapters.out.persistence;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {
    @Id
    private UUID id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String userRole;
    private String birthDate;
    private String nationality;
    private String address;
    // أضف هذه الحقول داخل الكلاس
    private String bloodType;
    private String diseaseType;
}