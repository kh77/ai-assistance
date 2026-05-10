package com.architect.apiassistant.model;

import java.util.List;

// Main response structure for the UI
public record ApiAssistantResponse(
    String description,
    List<ApiStep> steps,
    String technicalWarning,
    String serviceSource
) {}

