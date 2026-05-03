package com.student.service;

import com.student.model.Student;
import com.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * StudentService contains the business logic.
 * It sits between the Controller (API layer) and the Repository (database layer).
 */
@Service
public class StudentService {

    @Autowired  // Spring automatically injects the repository
    private StudentRepository studentRepository;

    /** Return all students from the database */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /** Find a single student by their ID */
    public Optional<Student> getStudentById(String id) {
        return studentRepository.findById(id);
    }

    /** Save a new student to the database */
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    /** Update an existing student's details */
    public Student updateStudent(String id, Student updatedData) {
        return studentRepository.findById(id)
            .map(existing -> {
                existing.setName(updatedData.getName());
                existing.setEmail(updatedData.getEmail());
                existing.setCourse(updatedData.getCourse());
                return studentRepository.save(existing);
            })
            .orElseThrow(() ->
                new RuntimeException("Student not found with id: " + id)
            );
    }

    /** Delete a student by their ID */
    public void deleteStudent(String id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }
}
