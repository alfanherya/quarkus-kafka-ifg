package com.herya.dto;

import java.time.LocalDateTime;

public class TransactionEvent {
    public String eventId;
    public String userId;
    public String eventType;
    public Double amount;
    public String item;
    public LocalDateTime eventTime;

    public TransactionEvent() {}

    public TransactionEvent(String eventId, String userId, String eventType,
                            Double amount, String item) {
        this.eventId = eventId;
        this.userId = userId;
        this.eventType = eventType;
        this.amount = amount;
        this.item = item;
        this.eventTime = LocalDateTime.now();
    }

    // Convert to JSON string
    public String toJson() {
        return String.format(
                "{\"eventId\":\"%s\",\"userId\":\"%s\",\"eventType\":\"%s\",\"amount\":%.2f,\"item\":\"%s\",\"eventTime\":\"%s\"}",
                eventId, userId, eventType, amount, item != null ? item : "", eventTime
        );
    }

    // Create from JSON string
    public static TransactionEvent fromJson(String json) {
        try {
            // Simple JSON parsing (for demo)
            json = json.replace("{", "").replace("}", "").replace("\"", "");
            String[] parts = json.split(",");

            String eventId = getValue(parts, "eventId:");
            String userId = getValue(parts, "userId:");
            String eventType = getValue(parts, "eventType:");
            Double amount = Double.parseDouble(getValue(parts, "amount:"));
            String item = getValue(parts, "item:");

            return new TransactionEvent(eventId, userId, eventType, amount, item);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse JSON: " + json, e);
        }
    }

    private static String getValue(String[] parts, String key) {
        for (String part : parts) {
            if (part.trim().startsWith(key)) {
                return part.trim().substring(key.length());
            }
        }
        return "";
    }

    @Override
    public String toString() {
        return toJson();
    }
}
