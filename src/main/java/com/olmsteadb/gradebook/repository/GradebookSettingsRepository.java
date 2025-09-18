package com.olmsteadb.gradebook.repository;

import com.olmsteadb.gradebook.model.GradebookSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GradebookSettingsRepository extends JpaRepository<GradebookSettings, Long> {

}