package com.architect.apiassistant.model;

public record FeedbackRequest(
    String responseId,
    boolean liked,
    String userComment
) {}