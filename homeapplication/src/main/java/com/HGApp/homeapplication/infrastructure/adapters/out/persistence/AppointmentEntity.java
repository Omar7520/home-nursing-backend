package com.HGApp.homeapplication.infrastructure.adapters.out.persistence;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "appointments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID patientId;

    @Column(nullable = false)
    private UUID nurseId;

    @Column(nullable = false)
    private LocalDateTime appointmentDate;

    private String serviceType;

    private String status; // PENDING, ACCEPTED, COMPLETED
}