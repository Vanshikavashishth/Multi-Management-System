package com.example.management.college.service;

import com.example.management.college.entity.Course;
import com.example.management.college.entity.Faculty;
import com.example.management.college.entity.Student;
import com.example.management.college.repository.CourseRepository;
import com.example.management.college.repository.FacultyRepository;
import com.example.management.college.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CollegeService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final FacultyRepository facultyRepository;

    @Transactional
    public Student enrollStudentInCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.getCourses().add(course);
        return studentRepository.save(student);
    }

    @Transactional
    public Course assignFacultyToCourse(Long facultyId, Long courseId) {
        Faculty faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setFaculty(faculty);
        return courseRepository.save(course);
    }

    public Set<Student> fetchStudentsPerCourse(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return course.getStudents();
    }

    public List<Course> fetchCoursesHandledByFaculty(Long facultyId) {
        return courseRepository.findByFacultyId(facultyId);
    }
}
