package org.example;

import java.math.BigDecimal;
import java.util.Map;

public class SpendingAnalytics {
    private String userId;
    private String period;
    private BigDecimal totalSpent;
    private BigDecimal averageTransaction;
    private Map<String, BigDecimal> spendingByCategory;
    private Map<String, Long> transactionCountByCategory;
    private BigDecimal largestTransaction;
    private int totalTransactions;

    public SpendingAnalytics() {
            }

    public SpendingAnalytics(String userId, String period, BigDecimal totalSpent,
                             BigDecimal averageTransaction, Map<String, BigDecimal> spendingByCategory,
                             Map<String, Long> transactionCountByCategory, BigDecimal largestTransaction,
                             int totalTransactions) {
        this.userId = userId;
        this.period = period;
        this.totalSpent = totalSpent;
        this.averageTransaction = averageTransaction;
        this.spendingByCategory = spendingByCategory;
        this.transactionCountByCategory = transactionCountByCategory;
        this.largestTransaction = largestTransaction;
        this.totalTransactions = totalTransactions;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }

    public BigDecimal getTotalSpent() { return totalSpent; }
    public void setTotalSpent(BigDecimal totalSpent) { this.totalSpent = totalSpent; }

    public BigDecimal getAverageTransaction() { return averageTransaction; }
    public void setAverageTransaction(BigDecimal averageTransaction) { this.averageTransaction = averageTransaction; }

    public Map<String, BigDecimal> getSpendingByCategory() { return spendingByCategory; }
    public void setSpendingByCategory(Map<String, BigDecimal> spendingByCategory) { this.spendingByCategory = spendingByCategory; }

    public Map<String, Long> getTransactionCountByCategory() { return transactionCountByCategory; }
    public void setTransactionCountByCategory(Map<String, Long> transactionCountByCategory) { this.transactionCountByCategory = transactionCountByCategory; }

    public BigDecimal getLargestTransaction() { return largestTransaction; }
    public void setLargestTransaction(BigDecimal largestTransaction) { this.largestTransaction = largestTransaction; }

    public int getTotalTransactions() { return totalTransactions; }
    public void setTotalTransactions(int totalTransactions) { this.totalTransactions = totalTransactions; }
}
