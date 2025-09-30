package com.herya.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_transactions")
public class UserTransaction extends PanacheEntity {
    public String userId;
    public String transactionType;
    public Double amount;
    public String productName;
    public java.time.LocalDateTime timestamp;
    public String status;

    // Default constructor
    public UserTransaction() {}

    public UserTransaction(String userId, String transactionType, Double amount,
                           String productName, String status) {
        this.userId = userId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.productName = productName;
        this.status = status;
        this.timestamp = java.time.LocalDateTime.now();
    }
}
