package com.olmsteadb.gradebook.repository;

import com.olmsteadb.gradebook.model.Grade;
import com.olmsteadb.gradebook.model.Student;
import com.olmsteadb.gradebook.model.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
    List<Grade> findByStudent(Student student);
    List<Grade> findByAssignment(Assignment assignment);
    Grade findByStudentAndAssignment(Student student, Assignment assignment);
    List<Grade> findByAssignmentOrderByStandardScoreDesc(Assignment assignment); //for ranking
}