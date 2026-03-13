package com.university.students.service;

import com.university.students.entity.Student;
import com.university.students.exception.InvalidInputException;
import com.university.students.exception.StudentNotFoundException;
import com.university.students.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Task 2: Throws StudentNotFoundException for invalid ID
    public Student getStudentById(Long id) {
        if (id <= 0) {
            throw new InvalidInputException("id", "Student ID must be a positive number");
        }
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student addStudent(Student student) {
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new InvalidInputException("name", "Student name cannot be blank");
        }
        if (student.getCgpa() < 0.0 || student.getCgpa() > 10.0) {
            throw new InvalidInputException("cgpa", "CGPA must be between 0.0 and 10.0");
        }
        if (student.getYear() < 1 || student.getYear() > 4) {
            throw new InvalidInputException("year", "Year must be between 1 and 4");
        }
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id);
    }
}
