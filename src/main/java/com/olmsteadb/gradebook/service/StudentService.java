package com.olmsteadb.gradebook.service;

import com.olmsteadb.gradebook.exception.ResourceNotFoundException;
import com.olmsteadb.gradebook.model.Grade;
import com.olmsteadb.gradebook.model.Student;
import com.olmsteadb.gradebook.repository.GradeRepository;
import com.olmsteadb.gradebook.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final GradeRepository gradeRepository;


    @Autowired
    public StudentService(StudentRepository studentRepository,
                          GradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName) {
        Student student = new Student(firstName, lastName);
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    public Student updateStudent(Long id, String firstName, String lastName) {
        Student student = getStudentById(id);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        Student student = getStudentById(id);

        //Check if they have grades
        List<Grade> existingGrades = gradeRepository.findByStudent(student);
        if (!existingGrades.isEmpty()) {
            throw new IllegalStateException("Cannot delete student: student has existing grades");
        }

        studentRepository.delete(student);
    }
}
