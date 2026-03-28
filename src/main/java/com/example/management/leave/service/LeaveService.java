package com.example.management.leave.service;

import com.example.management.leave.entity.Employee;
import com.example.management.leave.entity.LeaveRequest;
import com.example.management.leave.repository.EmployeeRepository;
import com.example.management.leave.repository.LeaveRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveService {

    private final EmployeeRepository employeeRepository;
    private final LeaveRequestRepository leaveRequestRepository;

    @Transactional
    public LeaveRequest applyForLeave(Long employeeId, LocalDate startDate, LocalDate endDate, String reason) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        LeaveRequest request = new LeaveRequest();
        request.setEmployee(employee);
        request.setStartDate(startDate);
        request.setEndDate(endDate);
        request.setReason(reason);
        request.setStatus("PENDING");

        return leaveRequestRepository.save(request);
    }

    @Transactional
    public LeaveRequest approveOrRejectLeave(Long leaveRequestId, String status) {
        LeaveRequest request = leaveRequestRepository.findById(leaveRequestId)
                .orElseThrow(() -> new RuntimeException("LeaveRequest not found"));

        request.setStatus(status.toUpperCase());
        return leaveRequestRepository.save(request);
    }

    public List<LeaveRequest> fetchLeaveHistory(Long employeeId) {
        return leaveRequestRepository.findByEmployeeId(employeeId);
    }
}
