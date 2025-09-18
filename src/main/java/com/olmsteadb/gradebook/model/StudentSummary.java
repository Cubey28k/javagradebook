package com.olmsteadb.gradebook.model;

import java.util.List;
import java.util.Map;

public class StudentSummary {
    private String studentName;
    private double overallAverage;
    private List<GradeSummary> gradesByAssignment;

    // Inner class for grade details
    public static class GradeSummary {
        private String assignmentName;
        private int standardScore;
        private int standardizedScore;
        private String comment;

        public GradeSummary(String assignmentName, int standardScore,
                            int standardizedScore, String comment) {
            this.assignmentName = assignmentName;
            this.standardScore = standardScore;
            this.standardizedScore = standardizedScore;
            this.comment = comment;
        }

        // Getters
        public String getAssignmentName() { return assignmentName; }
        public int getStandardScore() { return standardScore; }
        public int getStandardizedScore() { return standardizedScore; }
        public String getComment() { return comment; }
    }

    // Constructor
    public StudentSummary(String studentName, double overallAverage,
                          List<GradeSummary> gradesByAssignment) {
        this.studentName = studentName;
        this.overallAverage = overallAverage;
        this.gradesByAssignment = gradesByAssignment;
    }

    // Getters
    public String getStudentName() { return studentName; }
    public double getOverallAverage() { return overallAverage; }
    public List<GradeSummary> getGradesByAssignment() { return gradesByAssignment; }
}