package com.HGApp.homeapplication.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record Appointment(
        UUID id,
        UUID patientId,
        UUID nurseId,
        LocalDateTime appointmentDate,
        String serviceType,
        String status
) {}