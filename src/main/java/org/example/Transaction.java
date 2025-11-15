package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    private String transactionId;
    private String fromAccountId;
    private String toAccountId;
    private BigDecimal amount;
    private String currency;
    private TransactionType transactionType;
    private String category;
    private String description;
    private LocalDateTime transactionDate;
    private TransactionStatus status;

    public enum TransactionType {
        TRANSFER, PAYMENT, DEPOSIT, WITHDRAWAL
    }

    public enum TransactionStatus {
        PENDING, COMPLETED, FAILED, CANCELLED
    }

    public Transaction() {
            }

    public Transaction(String transactionId, String fromAccountId, String toAccountId,
                       BigDecimal amount, String currency, TransactionType transactionType,
                       String category, String description) {
        this.transactionId = transactionId;
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.amount = amount;
        this.currency = currency;
        this.transactionType = transactionType;
        this.category = category;
        this.description = description;
        this.transactionDate = LocalDateTime.now();
        this.status = TransactionStatus.PENDING;
    }


    public String getTransactionId() {
        return transactionId; }
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId; }

    public String getFromAccountId() {
        return fromAccountId; }
    public void setFromAccountId(String fromAccountId) {
        this.fromAccountId = fromAccountId; }

    public String getToAccountId() {
        return toAccountId; }
    public void setToAccountId(String toAccountId) {
        this.toAccountId = toAccountId; }

    public BigDecimal getAmount() {
        return amount; }
    public void setAmount(BigDecimal amount) {
        this.amount = amount; }

    public String getCurrency() {
        return currency; }
    public void setCurrency(String currency) {
        this.currency = currency; }

    public TransactionType getTransactionType() {
        return transactionType; }
    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType; }

    public String getCategory() {
        return category; }
    public void setCategory(String category) {
        this.category = category; }

    public String getDescription() {
        return description; }
    public void setDescription(String description) {
        this.description = description; }

    public LocalDateTime getTransactionDate() {
        return transactionDate; }
    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate; }

    public TransactionStatus getStatus() {
        return status; }
    public void setStatus(TransactionStatus status) {
        this.status = status; }
}
