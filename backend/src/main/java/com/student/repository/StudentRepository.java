package com.student.repository;

import com.student.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/**
 * StudentRepository extends MongoRepository.
 * Spring automatically provides these methods — no code needed:
 *   findAll()        → get all students
 *   findById(id)     → get one student
 *   save(student)    → insert or update
 *   deleteById(id)   → remove student
 */
@Repository
public interface StudentRepository extends MongoRepository<Student, String> {
    // MongoRepository<Student, String>:
    //   Student = the document type
    //   String  = the type of the ID field
}
