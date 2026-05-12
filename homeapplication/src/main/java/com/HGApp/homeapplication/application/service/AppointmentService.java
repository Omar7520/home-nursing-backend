package com.HGApp.homeapplication.application.service;

import com.HGApp.homeapplication.domain.model.Appointment;
import com.HGApp.homeapplication.domain.ports.in.BookAppointmentUseCase;
import com.HGApp.homeapplication.infrastructure.adapters.out.persistence.AppointmentEntity;
import com.HGApp.homeapplication.infrastructure.adapters.out.persistence.AppointmentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AppointmentService implements BookAppointmentUseCase {

    private final AppointmentJpaRepository appointmentRepo;

    @Override
    public Appointment book(Appointment appointment) {
        AppointmentEntity entity = new AppointmentEntity(
                UUID.randomUUID(),
                appointment.patientId(),
                appointment.nurseId(),
                appointment.appointmentDate(),
                appointment.serviceType(),
                "PENDING"
        );

        AppointmentEntity saved = appointmentRepo.save(entity);

        return new Appointment(
                saved.getId(),
                saved.getPatientId(),
                saved.getNurseId(),
                saved.getAppointmentDate(),
                saved.getServiceType(),
                saved.getStatus()
        );
    }
    // تعديل AppointmentService.java
    @Override
    public List<Appointment> getByNurseId(UUID nurseId) {
        return appointmentRepo.findByNurseId(nurseId)
                .stream()
                .map(entity -> new Appointment(
                        entity.getId(),
                        entity.getPatientId(),
                        entity.getNurseId(),
                        entity.getAppointmentDate(),
                        entity.getServiceType(),
                        entity.getStatus()
                )).toList();
    }
}