package com.herya.service;

import com.herya.dto.TransactionEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

import java.util.UUID;

@ApplicationScoped
public class EventProducer {
    @Inject
    @Channel("raw-events-out")
    Emitter<String> eventEmitter;

    public void generateSampleEvents() {
        String[] users = {"user001", "user002", "user003", "user004"};
        String[] eventTypes = {"user_login", "user_purchase", "user_logout"};
        String[] products = {"Laptop", "Mouse", "Keyboard", "Monitor", "Headphones"};

        for (int i = 0; i < 5; i++) {
            String userId = users[i % users.length];
            String eventType = eventTypes[i % eventTypes.length];
            Double amount = eventType.equals("user_purchase") ? (i + 1) * 100.0 : 0.0;
            String product = eventType.equals("user_purchase") ? products[i % products.length] : null;

            TransactionEvent event = new TransactionEvent(
                    UUID.randomUUID().toString(),
                    userId,
                    eventType,
                    amount,
                    product
            );

            eventEmitter.send(event.toJson());
            System.out.println("📨 Sent sample event: " + event.eventId);
        }
    }

    public void sendCustomEvent(String userId, String eventType, Double amount, String item) {
        TransactionEvent event = new TransactionEvent(
                UUID.randomUUID().toString(),
                userId,
                eventType,
                amount,
                item
        );

        eventEmitter.send(event.toJson());
        System.out.println("📨 Sent custom event: " + event.eventId);
    }
}
