package com.olmsteadb.gradebook.service;

import com.olmsteadb.gradebook.exception.ResourceNotFoundException;
import com.olmsteadb.gradebook.model.*;
import com.olmsteadb.gradebook.repository.GradeRepository;
import com.olmsteadb.gradebook.repository.StudentRepository;
import com.olmsteadb.gradebook.repository.AssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradeService {
    private final GradeRepository gradeRepository;
    private final StudentRepository studentRepository;
    private final AssignmentRepository assignmentRepository;
    private final GradebookSettingsService settingsService;

    @Autowired
    public GradeService(GradeRepository gradeRepository,
                        StudentRepository studentRepository,
                        AssignmentRepository assignmentRepository,
                        GradebookSettingsService settingsService) {
        this.gradeRepository = gradeRepository;
        this.studentRepository = studentRepository;
        this.assignmentRepository = assignmentRepository;
        this.settingsService = settingsService;
    }

    public Grade addGrade(Long studentId, Long assignmentId, Integer standardScore,
                          Integer standardizedScore, String comment) {

        //get current grading system setting
        GradebookSettings settings = settingsService.getCurrentSettings();

        //validation based on current setting
        if (settings.isUseStandardGrading()) {
            if (standardScore == null) {
                throw new IllegalArgumentException("Standard score is required when using 100-point grading system.");
            }
        } else {
            if (standardizedScore == null) {
                throw new IllegalArgumentException("Standardized score is required when using 4-point grading system.");
            }
        }

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));

        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found with id: " + assignmentId));

        if (standardScore > assignment.getMaxScore()) {
            throw new IllegalArgumentException("Standard score cannot exceed maximum score of" + assignment.getMaxScore());
        }

        if (standardizedScore > assignment.getMaxLevel()) {
            throw new IllegalArgumentException("Standardized score cannot exceed maximum level of" + assignment.getMaxLevel());
        }

        Grade grade = new Grade(student, assignment, standardScore, standardizedScore, comment);
        return gradeRepository.save(grade);
    }

    public List<Grade> getStudentGrades(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return gradeRepository.findByStudent(student);
    }

    public Grade updateGrade(Long id, Integer standardScore, Integer standardizedScore, String comment) {
        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Grade not found with id: " + id));

        if (standardScore > grade.getAssignment().getMaxScore()) {
            throw new IllegalArgumentException("Standard score cannot exceed maximum score of" +
                    grade.getAssignment().getMaxScore());
        }

        grade.setStandardScore(standardScore);
        grade.setStandardizedScore(standardizedScore);
        grade.setComment(comment);

        return gradeRepository.save(grade);
    }

    public void deleteGrade(Long id) {
        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Grade not found with id: " + id));
        gradeRepository.delete(grade);
    }

    public AssignmentStats getAssignmentStats(Long assignmentId) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found with id: " + assignmentId));

        List<Grade> grades = gradeRepository.findByAssignment(assignment);

        if (grades.isEmpty()) {
            return new AssignmentStats(0, 0, 0, 0, assignment.getName());
        }

        double average = grades.stream()
                .mapToInt(Grade::getStandardScore)
                .average()
                .orElse(0.0);

        int highest = grades.stream()
                .mapToInt(Grade::getStandardScore)
                .max()
                .orElse(0);

        int lowest = grades.stream()
                .mapToInt(Grade::getStandardScore)
                .min()
                .orElse(0);

        return new AssignmentStats(average, highest, lowest, grades.size(),
                assignment.getName());
    }

    public StudentSummary getStudentSummary(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));

        List<Grade> grades = gradeRepository.findByStudent(student);

        List<StudentSummary.GradeSummary> gradeSummaries = grades.stream()
                .map(grade -> new StudentSummary.GradeSummary(
                        grade.getAssignment().getName(),
                        grade.getStandardScore(),
                        grade.getStandardizedScore(),
                        grade.getComment()
                ))
                .toList();

        double overallAverage = grades.stream()
                .mapToInt(Grade::getStandardScore)
                .average()
                .orElse(0.0);

        return new StudentSummary(
                student.getFirstName() + " " + student.getLastName(),
                overallAverage,
                gradeSummaries
        );
    }
}
