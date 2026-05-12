package com.HGApp.homeapplication.infrastructure.adapters.in.web;

import com.HGApp.homeapplication.domain.model.Appointment;
import com.HGApp.homeapplication.domain.ports.in.BookAppointmentUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/appointments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final BookAppointmentUseCase bookAppointmentUseCase;

    @PostMapping("/book")
    public Appointment book(@RequestBody Appointment appointment) {
        return bookAppointmentUseCase.book(appointment);
    }
    @GetMapping("/nurse/{nurseId}")
    public List<Appointment> getByNurse(@PathVariable UUID nurseId) {
        return bookAppointmentUseCase.getByNurseId(nurseId);
    }
}