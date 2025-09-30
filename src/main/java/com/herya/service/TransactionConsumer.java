package com.herya.service;

import com.herya.dto.ProcessedEvent;
import com.herya.dto.TransactionEvent;
import com.herya.entity.UserTransaction;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class TransactionConsumer {

    @Inject
    @Channel("processed-events-out")
    Emitter<String> processedEventEmitter;

    @Incoming("transactions-in")  // INCOMING dari raw-transactions
    @Transactional
    public void processTransaction(String message) {
        System.out.println("🔔 Received raw message: " + message);

        try {
            // Parse JSON message to TransactionEvent
            TransactionEvent event = TransactionEvent.fromJson(message);
            System.out.println("📋 Parsed event: " + event.eventId);

            // 1. Data Manipulation
            String transactionType = convertEventType(event.eventType);
            Double processedAmount = calculateProcessedAmount(event.amount, event.eventType);
            String status = "SUCCESS";

            // 2. Save to Database
            UserTransaction transaction = new UserTransaction(
                    event.userId,
                    transactionType,
                    processedAmount,
                    event.item,
                    status
            );
            transaction.persist();

            System.out.println("💾 Saved to DB: " + event.eventId);

            // 3. Send processed event to another topic
            ProcessedEvent processedEvent = new ProcessedEvent(
                    event.eventId,
                    event.userId,
                    transactionType,
                    processedAmount,
                    "PROCESSED",
                    "Transaction successfully processed and stored"
            );

            processedEventEmitter.send(processedEvent.toJson());
            System.out.println("📤 Sent processed event: " + event.eventId);

        } catch (Exception e) {
            System.err.println("❌ Error processing message: " + message);
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();

            // Send error event
            ProcessedEvent errorEvent = new ProcessedEvent(
                    "unknown",
                    "unknown",
                    "ERROR",
                    0.0,
                    "FAILED",
                    "Processing failed: " + e.getMessage()
            );
            processedEventEmitter.send(errorEvent.toJson());
        }
    }

    private String convertEventType(String eventType) {
        return switch (eventType) {
            case "user_login" -> "LOGIN";
            case "user_purchase" -> "PURCHASE";
            case "user_logout" -> "LOGOUT";
            default -> "UNKNOWN";
        };
    }

    private Double calculateProcessedAmount(Double amount, String eventType) {
        if (amount == null) return 0.0;

        if ("user_purchase".equals(eventType)) {
            return amount * 1.1; // 10% tax
        }
        return amount;
    }
}
