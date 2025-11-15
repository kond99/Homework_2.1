package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.LinkedHashMap;

public class TransactionAnalyticsService  {

    private List<Transaction> transactions;

    public TransactionAnalyticsService(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    /**
     * Получение аналитики расходов за период
     */
    public SpendingAnalytics getSpendingAnalytics(String userId, LocalDate startDate, LocalDate endDate) {
        List<Transaction> userTransactions = filterUserTransactions(userId, startDate, endDate);

        BigDecimal totalSpent = calculateTotalSpent(userTransactions);
        BigDecimal averageTransaction = calculateAverageTransaction(userTransactions);
        Map<String, BigDecimal> spendingByCategory = calculateSpendingByCategory(userTransactions);
        Map<String, Long> transactionCountByCategory = calculateTransactionCountByCategory(userTransactions);
        BigDecimal largestTransaction = findLargestTransaction(userTransactions);

        String period = startDate + " to " + endDate;

        return new SpendingAnalytics(
                userId, period, totalSpent, averageTransaction,
                spendingByCategory, transactionCountByCategory,
                largestTransaction, userTransactions.size());
    }

    /**
     * Аналитика расходов по месяцам
     */
    public Map<YearMonth, BigDecimal> getMonthlySpending(String userId, int monthsBack) {
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusMonths(monthsBack);

        List<Transaction> userTransactions = filterUserTransactions(userId, startDate, endDate);

        return userTransactions.stream()
                .collect(Collectors.groupingBy(
                        transaction -> YearMonth.from(transaction.getTransactionDate()),
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Transaction::getAmount,
                                BigDecimal::add
                        )
                ));
    }

    /**
     * Топ категорий по расходам
     */
    public Map<String, BigDecimal> getTopSpendingCategories(String userId, int limit, LocalDate startDate, LocalDate endDate) {
        List<Transaction> userTransactions = filterUserTransactions(userId, startDate, endDate);
        Map<String, BigDecimal> spendingByCategory = calculateSpendingByCategory(userTransactions);

        return spendingByCategory.entrySet().stream()
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue().reversed())
                .limit(limit)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new));
    }

    /**
     * Анализ трат по дням недели
     */
    public Map<String, BigDecimal> getSpendingByDayOfWeek(String userId, LocalDate startDate, LocalDate endDate) {
        List<Transaction> userTransactions = filterUserTransactions(userId, startDate, endDate);

        Map<String, BigDecimal> spendingByDay = userTransactions.stream()
                .collect(Collectors.groupingBy(
                        transaction -> transaction.getTransactionDate().getDayOfWeek().toString(),
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Transaction::getAmount,
                                BigDecimal::add
                        )
                ));

        // Ensure all days are present
        String[] days = {"MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"};
        for (String day : days) {
            spendingByDay.putIfAbsent(day, BigDecimal.ZERO);
        }

        return spendingByDay;
    }

    /**
     * Поиск необычных трат (аномалий)
     */
    public List<Transaction> findSpendingAnomalies(String userId, LocalDate startDate, LocalDate endDate) {
        List<Transaction> userTransactions = filterUserTransactions(userId, startDate, endDate);

        if (userTransactions.isEmpty()) {
            return Collections.emptyList();
        }

        // Calculate average and standard deviation
        BigDecimal average = calculateAverageTransaction(userTransactions);
        BigDecimal standardDeviation = calculateStandardDeviation(userTransactions, average);

        // Threshold for anomalies (2 standard deviations from mean)
        BigDecimal threshold = average.add(standardDeviation.multiply(BigDecimal.valueOf(2)));

        return userTransactions.stream()
                .filter(transaction -> transaction.getAmount().compareTo(threshold) > 0)
                .sorted((t1, t2) -> t2.getAmount().compareTo(t1.getAmount()))
                .collect(Collectors.toList());
    }

    /**
     * Сравнение трат с предыдущим периодом
     */
    public Map<String, Object> compareWithPreviousPeriod(String userId, LocalDate currentStart, LocalDate currentEnd) {
        // Calculate duration for previous period
        long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(currentStart, currentEnd);
        LocalDate previousStart = currentStart.minusDays(daysBetween + 1);
        LocalDate previousEnd = currentStart.minusDays(1);

        BigDecimal currentSpending = calculateTotalSpent(filterUserTransactions(userId, currentStart, currentEnd));
        BigDecimal previousSpending = calculateTotalSpent(filterUserTransactions(userId, previousStart, previousEnd));

        BigDecimal difference = currentSpending.subtract(previousSpending);
        BigDecimal percentageChange = previousSpending.compareTo(BigDecimal.ZERO) != 0 ?
                difference.divide(previousSpending, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100)) :
                BigDecimal.ZERO;

        Map<String, Object> comparison = new HashMap<>();
        comparison.put("currentPeriodSpending", currentSpending);
        comparison.put("previousPeriodSpending", previousSpending);
        comparison.put("absoluteChange", difference);
        comparison.put("percentageChange", percentageChange);
        comparison.put("currentPeriod", currentStart + " to " + currentEnd);
        comparison.put("previousPeriod", previousStart + " to " + previousEnd);

        return comparison;
    }

    // Вспомогательные методы

    private List<Transaction> filterUserTransactions(String userId, LocalDate startDate, LocalDate endDate) {
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);

        return transactions.stream()
                .filter(t -> t.getFromAccountId() != null && t.getFromAccountId().startsWith(userId))
                .filter(t -> t.getTransactionDate().isAfter(startDateTime) && t.getTransactionDate().isBefore(endDateTime))
                .filter(t -> t.getStatus() == Transaction.TransactionStatus.COMPLETED)
                .filter(t -> t.getAmount().compareTo(BigDecimal.ZERO) > 0)
                .collect(Collectors.toList());
    }

    private BigDecimal calculateTotalSpent(List<Transaction> transactions) {
        return transactions.stream()
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal calculateAverageTransaction(List<Transaction> transactions) {
        if (transactions.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal total = calculateTotalSpent(transactions);
        return total.divide(BigDecimal.valueOf(transactions.size()), 2, RoundingMode.HALF_UP);
    }

    private Map<String, BigDecimal> calculateSpendingByCategory(List<Transaction> transactions) {
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getCategory,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Transaction::getAmount,
                                BigDecimal::add
                        )
                ));
    }

    private Map<String, Long> calculateTransactionCountByCategory(List<Transaction> transactions) {
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getCategory,
                        Collectors.counting()
                ));
    }

    private BigDecimal findLargestTransaction(List<Transaction> transactions) {
        return transactions.stream()
                .map(Transaction::getAmount)
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);
    }

    private BigDecimal calculateStandardDeviation(List<Transaction> transactions, BigDecimal mean) {
        if (transactions.size() <= 1) {
            return BigDecimal.ZERO;
        }

        BigDecimal variance = transactions.stream()
                .map(Transaction::getAmount)
                .map(amount -> amount.subtract(mean).pow(2))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(transactions.size() - 1), 10, RoundingMode.HALF_UP);

        return new BigDecimal(Math.sqrt(variance.doubleValue()));
    }
}
