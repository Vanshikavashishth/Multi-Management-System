package com.example.management.leave.controller;

import com.example.management.leave.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/leave")
@RequiredArgsConstructor
public class LeaveController {
    private final LeaveService leaveService;

    @PostMapping("/apply")
    public String apply(@RequestParam Long employeeId, @RequestParam String startDate, @RequestParam String endDate,
            @RequestParam String reason) {
        leaveService.applyForLeave(employeeId, LocalDate.parse(startDate), LocalDate.parse(endDate), reason);
        return "Leave applied.";
    }

    @PostMapping("/approveReject")
    public String approveReject(@RequestParam Long requestId, @RequestParam String status) {
        leaveService.approveOrRejectLeave(requestId, status);
        return "Leave request marked as " + status;
    }

    @GetMapping("/history/{employeeId}")
    public List<String> history(@PathVariable Long employeeId) {
        return leaveService.fetchLeaveHistory(employeeId).stream()
                .map(r -> "From: " + r.getStartDate() + " To: " + r.getEndDate() + " - " + r.getStatus())
                .collect(Collectors.toList());
    }
}
