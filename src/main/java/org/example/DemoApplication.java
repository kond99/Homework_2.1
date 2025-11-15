package org.example;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class DemoApplication {
    public static void main(String[] args) {
        // Создаем тестовые транзакции
        List<Transaction> transactions = Arrays.asList(
                new Transaction("1", "user1_acc1", "merchant1",
                        new BigDecimal("1500.00"), "RUB", Transaction.TransactionType.PAYMENT,
                        "FOOD", "Supermarket"),
                new Transaction("2", "user1_acc1", "merchant2",
                        new BigDecimal("250.00"), "RUB", Transaction.TransactionType.PAYMENT,
                        "TRANSPORT", "Taxi"),
                new Transaction("3", "user1_acc2", "merchant3",
                        new BigDecimal("5000.00"), "RUB", Transaction.TransactionType.PAYMENT,
                        "ELECTRONICS", "Laptop")
        );

        // Устанавливаем статус выполненных транзакций
        transactions.forEach(t -> t.setStatus(Transaction.TransactionStatus.COMPLETED));

        // Создаем сервис аналитики
        TransactionAnalyticsService analyticsService = new TransactionAnalyticsService(transactions);

        // Получаем аналитику
        LocalDate startDate = LocalDate.now().minusMonths(1);
        LocalDate endDate = LocalDate.now();

        SpendingAnalytics analytics = analyticsService.getSpendingAnalytics("user1", startDate, endDate);

        System.out.println("Total spent: " + analytics.getTotalSpent());
        System.out.println("Spending by category: " + analytics.getSpendingByCategory());
    }
}
