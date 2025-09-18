package com.olmsteadb.gradebook.service;

import com.olmsteadb.gradebook.model.GradebookSettings;
import com.olmsteadb.gradebook.repository.GradebookSettingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GradebookSettingsService {
    private final GradebookSettingsRepository settingsRepository;

    @Autowired
    public GradebookSettingsService(GradebookSettingsRepository settingsRepository) {
        this.settingsRepository = settingsRepository;
    }

    public GradebookSettings getCurrentSettings() {
        return settingsRepository.findAll()
                .stream()
                .findFirst()
                .orElseGet(() -> {
                    GradebookSettings defaultSettings = new GradebookSettings();
                    return settingsRepository.save(defaultSettings);
                });
    }

    public GradebookSettings switchGradingSystem(boolean useStandardGrading) {
        GradebookSettings settings = getCurrentSettings();
        settings.setUseStandardGrading(useStandardGrading);
        return settingsRepository.save(settings);
    }
}
