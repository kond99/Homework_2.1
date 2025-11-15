package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Account {
    private String accountId;
    private String userId;
    private String accountNumber;
    private BigDecimal balance;
    private String currency;
    private AccountType accountType;
    private LocalDateTime createdAt;
    private boolean active;

    public enum AccountType {
        CHECKING, SAVINGS, CREDIT, INVESTMENT}

    public Account() {
    }

    public Account(String accountId, String userId, String accountNumber,
                   BigDecimal balance, String currency, AccountType accountType) {
        this.accountId = accountId;
        this.userId = userId;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.currency = currency;
        this.accountType = accountType;
        this.createdAt = LocalDateTime.now();
        this.active = true;}

    public String getAccountId() {
        return accountId;}
    public void setAccountId(String accountId) {
        this.accountId = accountId;}

    public String getUserId() {
        return userId;}
    public void setUserId(String userId) {
        this.userId = userId;}

    public String getAccountNumber() {
        return accountNumber;}
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;}

    public BigDecimal getBalance() {
        return balance;}
    public void setBalance(BigDecimal balance) {
        this.balance = balance;}

    public String getCurrency() {
        return currency;}
    public void setCurrency(String currency) {
        this.currency = currency;}

    public AccountType getAccountType() {
        return accountType;}
    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;}

    public LocalDateTime getCreatedAt() {
        return createdAt;}
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;}

    public boolean isActive() {
        return active;}
    public void setActive(boolean active) {
        this.active = active;}
}
