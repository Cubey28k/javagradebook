package com.olmsteadb.gradebook.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

@Entity
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Student must be specified")
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @NotNull(message = "Assignment must be specified")
    @ManyToOne
    @JoinColumn(name = "assignment_id")
    private Assignment assignment;

    @Min(value = 0, message = "Standard score must be at least 0")
    @Max(value = 100, message = "Standard score must be at most 100")
    private Integer standardScore;  // Used for 1-100 system

    @Min(value = 1, message = "Standardized score must be at least 1")
    @Max(value = 4, message = "Standardized score must be at most 4")
    private Integer standardizedScore; // Used for 1-4 system

    private String comment; //feedback

    public Grade() {
    }

    public Grade(Long id, Student student, Assignment assignment, Integer standardScore, Integer standardizedScore, String comment) {
        this.id = id;
        this.student = student;
        this.assignment = assignment;
        this.standardScore = standardScore;
        this.standardizedScore = standardizedScore;
        this.comment = comment;
    }

    public Grade(Student student, Assignment assignment, Integer standardScore, Integer standardizedScore, String comment) {
        this.student = student;
        this.assignment = assignment;
        this.standardScore = standardScore;
        this.standardizedScore = standardizedScore;
        this.comment = comment;
    }

    public Long getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public Assignment getAssignment() {
        return assignment;
    }

    public Integer getStandardScore() {
        return standardScore;
    }

    public Integer getStandardizedScore() {
        return standardizedScore;
    }

    public String getComment() {
        return comment;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setAssignment(Assignment assignment) {
        this.assignment = assignment;
    }

    public void setStandardScore(Integer standardScore) {
        this.standardScore = standardScore;
    }

    public void setStandardizedScore(Integer standardizedScore) {
        this.standardizedScore = standardizedScore;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
