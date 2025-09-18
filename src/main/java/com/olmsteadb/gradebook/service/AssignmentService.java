package com.olmsteadb.gradebook.service;

import com.olmsteadb.gradebook.exception.ResourceNotFoundException;
import com.olmsteadb.gradebook.model.Assignment;
import com.olmsteadb.gradebook.model.Grade;
import com.olmsteadb.gradebook.model.GradebookSettings;
import com.olmsteadb.gradebook.repository.AssignmentRepository;
import com.olmsteadb.gradebook.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AssignmentService {
    private final AssignmentRepository assignmentRepository;
    private final GradeRepository gradeRepository;
    private final GradebookSettingsService settingsService;

    @Autowired
    public AssignmentService(AssignmentRepository assignmentRepository,
                             GradeRepository gradeRepository,
                             GradebookSettingsService settingsService) {
        this.assignmentRepository = assignmentRepository;
        this.gradeRepository = gradeRepository;
        this.settingsService = settingsService;
    }

    public Assignment createAssignment(String name, String description, Integer maxScore, Integer maxLevel) {
        // Get current grading system setting
        GradebookSettings settings = settingsService.getCurrentSettings();

        // Validation based on current setting
        if(settings.isUseStandardGrading()) {
            if (maxScore == null) {
                throw new IllegalArgumentException("Standard score is required when using 100-point grading system.");
            }
        } else {
            if (maxLevel == null) {
                throw new IllegalArgumentException("Standardized score is required when using 4-point grading system.");
            }
        }

        Assignment assignment = new Assignment(name, description, maxScore, maxLevel);
        return assignmentRepository.save(assignment);
    }

    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    public Assignment getAssignmentById(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found with id: " + id));
    }

    public Assignment updateAssignment(Long id, String name, String description, Integer maxScore, Integer maxLevel) {
        Assignment assignment = getAssignmentById(id);
        GradebookSettings settings = settingsService.getCurrentSettings();

        // Validation based on current setting
        if (settings.isUseStandardGrading()) {
            if (maxScore == null) {
                throw new IllegalArgumentException("Standard score is required when using 100-point grading system.");
            }
        } else {
            if (maxLevel == null) {
                throw new IllegalArgumentException("Standardized score is required when using 4-point grading system.");
            }
        }

        // Check if there are grades using current maxScore
        List<Grade> existingGrades = gradeRepository.findByAssignment(assignment);
        if (!existingGrades.isEmpty() && !assignment.getMaxScore().equals(maxScore)) {
            throw new IllegalStateException("Cannot change max score: assignment has existing grades");
        }

        assignment.setName(name);
        assignment.setDescription(description);
        assignment.setMaxScore(maxScore);
        assignment.setMaxLevel(maxLevel);
        return assignmentRepository.save(assignment);
    }

    public void deleteAssignment(Long id) {
        Assignment assignment = getAssignmentById(id);

        // Check if there are any grades
        List<Grade> existingGrades = gradeRepository.findByAssignment(assignment);
        if (!existingGrades.isEmpty()) {
            throw new IllegalStateException("Cannot delete assignment: assignment has existing grades");
        }

        assignmentRepository.delete(assignment);
    }
}