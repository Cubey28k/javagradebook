package com.olmsteadb.gradebook.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class GradebookSettings {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean useStandardGrading; // true for 1-100, false for 1-4

    public GradebookSettings() {
        this.useStandardGrading = true;
    }

    public GradebookSettings(boolean useStandardGrading) {
        this.useStandardGrading = useStandardGrading;
    }

    public Long getId() {
        return id;
    }

    public boolean isUseStandardGrading() {
        return useStandardGrading;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUseStandardGrading(boolean useStandardGrading) {
        this.useStandardGrading = useStandardGrading;
    }
}