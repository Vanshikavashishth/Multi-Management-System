package com.example.management.college.controller;

import com.example.management.college.entity.Student;
import com.example.management.college.service.CollegeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/college")
@RequiredArgsConstructor
public class CollegeController {
    private final CollegeService collegeService;

    @PostMapping("/enroll")
    public String enroll(@RequestParam Long studentId, @RequestParam Long courseId) {
        collegeService.enrollStudentInCourse(studentId, courseId);
        return "Student " + studentId + " enrolled in Course " + courseId;
    }

    @PostMapping("/assign")
    public String assignFaculty(@RequestParam Long facultyId, @RequestParam Long courseId) {
        collegeService.assignFacultyToCourse(facultyId, courseId);
        return "Faculty " + facultyId + " assigned to Course " + courseId;
    }

    @GetMapping("/course/{courseId}/students")
    public List<String> fetchStudents(@PathVariable Long courseId) {
        return collegeService.fetchStudentsPerCourse(courseId).stream()
                .map(Student::getName)
                .collect(Collectors.toList());
    }
}
