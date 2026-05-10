package com.architect.apiassistant.model;

public record ApiStep(
    int order,
    String operationName,
    String curlCommand,
    String expectedResponse
) {}
