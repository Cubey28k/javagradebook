package com.olmsteadb.gradebook.controller;

import com.olmsteadb.gradebook.model.Grade;
import com.olmsteadb.gradebook.service.GradeService;
import com.olmsteadb.gradebook.model.AssignmentStats;
import com.olmsteadb.gradebook.model.StudentSummary;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
public class GradeController {
    private final GradeService gradeService;

    @Autowired
    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }

    @PostMapping
    public Grade addGrade(@Valid @RequestBody Grade grade) {
        return gradeService.addGrade(
                grade.getStudent().getId(),
                grade.getAssignment().getId(),
                grade.getStandardScore(),
                grade.getStandardizedScore(),
                grade.getComment()
        );
    }

    @GetMapping("/student/{studentId}")
    public List<Grade> getStudentGrades(@PathVariable Long studentId) {
        return gradeService.getStudentGrades(studentId);
    }

    @PutMapping("/{id}") //specifies where to get the id
    public Grade updateGrade(@PathVariable Long id, @Valid @RequestBody Grade grade) {
        return gradeService.updateGrade(id,
                grade.getStandardScore(),
                grade.getStandardizedScore(),
                grade.getComment());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGrade(@PathVariable Long id) {
        gradeService.deleteGrade(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/assignment/{assignmentId}/stats")
    public AssignmentStats getAssignmentStats(@PathVariable Long assignmentId) {
        return gradeService.getAssignmentStats(assignmentId);
    }

    @GetMapping("/students/{studentId}/summary")
    public StudentSummary getStudentSummary(@PathVariable Long studentId) {
        return gradeService.getStudentSummary(studentId);
    }
}
