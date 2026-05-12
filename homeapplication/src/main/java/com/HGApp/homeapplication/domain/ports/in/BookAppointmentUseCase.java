package com.HGApp.homeapplication.domain.ports.in;

import com.HGApp.homeapplication.domain.model.Appointment;
import java.util.List;
import java.util.UUID;

public interface BookAppointmentUseCase {
    Appointment book(Appointment appointment);

    List<Appointment> getByNurseId(UUID nurseId);
}