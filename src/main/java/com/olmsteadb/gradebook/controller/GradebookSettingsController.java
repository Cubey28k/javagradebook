package com.olmsteadb.gradebook.controller;

import com.olmsteadb.gradebook.model.GradebookSettings;
import com.olmsteadb.gradebook.service.GradebookSettingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settings")
public class GradebookSettingsController {
    private final GradebookSettingsService settingsService;

    @Autowired
    public GradebookSettingsController(GradebookSettingsService settingsService) {
        this.settingsService = settingsService;
    }

    @GetMapping
    public GradebookSettings getCurrentSettings() {
        return settingsService.getCurrentSettings();
    }

    @PostMapping("/standard-grading")
    public GradebookSettings enableStandardGrading() {
        return settingsService.switchGradingSystem(true);
    }

    @PostMapping("/standardized-grading")
    public GradebookSettings enableStandardizedGrading() {
        return settingsService.switchGradingSystem(false);
    }
}
