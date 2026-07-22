package com.sujal.expense_traker.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

@Entity
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message = "Title can't be empty")
    private String title;
    @NotBlank(message = "Category can't be null")
    private String category;
    private LocalDateTime createdAt= java.time.LocalDateTime.now();
    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater then 0")
    private Double amount;
    @NotBlank(message = "PaymentMode can't be empty")
    private String paymentMode;
    @NotBlank(message = "Description can't be empty")
    private String description;

    public String getCategory() {
        return category;
    }

    public Expense setCategory(String category) {
        this.category = category;
        return this;
    }

    public long getId() {
        return id;
    }

    public Expense setId(long id) {
        this.id = id;
        return this;
    }

    public String getTitle() {
        return title;
    }

    public Expense setTitle(String title) {
        this.title = title;
        return this;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Double getAmount() {
        return amount;
    }

    public Expense setAmount(Double amount) {
        this.amount = amount;
        return this;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public Expense setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Expense setDescription(String description) {
        this.description = description;
        return this;
    }

}
