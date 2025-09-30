package com.herya.dto;

public class ProcessedEvent {
    public String originalEventId;
    public String userId;
    public String processedType;
    public Double processedAmount;
    public String status;
    public String message;

    public ProcessedEvent() {}

    public ProcessedEvent(String originalEventId, String userId, String processedType,
                          Double processedAmount, String status, String message) {
        this.originalEventId = originalEventId;
        this.userId = userId;
        this.processedType = processedType;
        this.processedAmount = processedAmount;
        this.status = status;
        this.message = message;
    }

    // Convert to JSON string
    public String toJson() {
        return String.format(
                "{\"originalEventId\":\"%s\",\"userId\":\"%s\",\"processedType\":\"%s\",\"processedAmount\":%.2f,\"status\":\"%s\",\"message\":\"%s\"}",
                originalEventId, userId, processedType, processedAmount, status, message
        );
    }

    @Override
    public String toString() {
        return toJson();
    }
}
