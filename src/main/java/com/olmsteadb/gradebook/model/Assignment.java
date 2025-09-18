package com.olmsteadb.gradebook.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

@Entity
public class Assignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Name must be specified")
    @NotEmpty(message = "Name must be specified")
    private String name;

    @NotNull(message = "Description must be specified, or N/A")
    @NotEmpty(message = "Description cannot be empty")
    private String description;

//    @NotNull(message = "Max score is required")
    @Min(value = 0, message = "Max score cannot be negative")
    @Max(value = 100, message = "Max score cannot exceed 100")
    private Integer maxScore;// References 100-point

//    @NotNull(message = "Max level is required")
    @Min(value = 1, message = "Max level must be at least 1")
    @Max(value = 4, message = "Max level cannot exceed 4")
    private Integer maxLevel;// References 1-4 system

    public Assignment() {
    }

    public Assignment(String name, String description, Integer maxScore, Integer maxLevel) {
        this.name = name;
        this.description = description;
        this.maxScore = maxScore;
        this.maxLevel = maxLevel;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Integer getMaxScore() {
        return maxScore;
    }

    public Integer getMaxLevel() {
        return maxLevel;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setMaxScore(Integer maxScore) {
        this.maxScore = maxScore;
    }

    public void setMaxLevel(Integer maxLevel) {
        this.maxLevel = maxLevel;
    }
}
