package com.example.management.hospital.controller;

import com.example.management.hospital.entity.Doctor;
import com.example.management.hospital.entity.Patient;
import com.example.management.hospital.service.HospitalService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/hospital")
@RequiredArgsConstructor
public class HospitalController {
    private final HospitalService hospitalService;

    @PostMapping("/doctor")
    public String addDoctor(@RequestParam String name, @RequestParam String specialization) {
        Doctor d = new Doctor();
        d.setName(name);
        d.setSpecialization(specialization);
        hospitalService.addDoctor(d);
        return "Doctor added successfully.";
    }

    @PostMapping("/patient")
    public String addPatient(@RequestParam String name, @RequestParam String contactInfo) {
        Patient p = new Patient();
        p.setName(name);
        p.setContactInfo(contactInfo);
        hospitalService.addPatient(p);
        return "Patient added successfully.";
    }

    @PostMapping("/appointment")
    public String bookAppointment(@RequestParam Long doctorId, @RequestParam Long patientId,
            @RequestParam String date) {
        hospitalService.bookAppointment(doctorId, patientId, LocalDate.parse(date));
        return "Appointment booked for " + date;
    }

    @GetMapping("/appointments/{doctorId}")
    public List<String> getDoctorAppointments(@PathVariable Long doctorId) {
        return hospitalService.fetchAppointmentsForDoctor(doctorId).stream()
                .map(a -> "Date: " + a.getAppointmentDate() + " - Status: " + a.getStatus())
                .collect(Collectors.toList());
    }
}
