package com.HGApp.homeapplication.infrastructure.adapters.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
import java.util.List;

public interface AppointmentJpaRepository extends JpaRepository<AppointmentEntity, UUID> {

    // هاد الميثود عشان تجيب كل مواعيد مريض معين
    List<AppointmentEntity> findByPatientId(UUID patientId);

    // وهاد عشان  المواعيد الخاصة بممرض معين
    List<AppointmentEntity> findByNurseId(UUID nurseId);
}