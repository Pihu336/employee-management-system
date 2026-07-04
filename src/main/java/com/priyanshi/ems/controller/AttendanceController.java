package com.priyanshi.ems.controller;

import com.priyanshi.ems.model.Attendance;
import com.priyanshi.ems.repository.AttendanceRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceRepository attendanceRepository;

    @Autowired
    public AttendanceController(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Attendance markAttendance(@Valid @RequestBody Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    @GetMapping("/employee/{employeeId}")
    public List<Attendance> getAttendanceForEmployee(@PathVariable Long employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId);
    }
}
