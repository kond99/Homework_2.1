package org.example;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;


public class AnalyticsController {

    private final TransactionAnalyticsService analyticsService;

    public AnalyticsController(TransactionAnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/spending/{userId}")
    public ResponseEntity<SpendingAnalytics> getSpendingAnalytics(
            @PathVariable String userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        SpendingAnalytics analytics = analyticsService.getSpendingAnalytics(userId, startDate, endDate);
        return ResponseEntity.ok(analytics);
    }

    @GetMapping("/monthly-spending/{userId}")
    public ResponseEntity<Map<YearMonth, BigDecimal>> getMonthlySpending(
            @PathVariable String userId,
            @RequestParam(defaultValue = "6") int months) {

        Map<YearMonth, BigDecimal> monthlySpending = analyticsService.getMonthlySpending(userId, months);
        return ResponseEntity.ok(monthlySpending);
    }

    @GetMapping("/top-categories/{userId}")
    public ResponseEntity<Map<String, BigDecimal>> getTopCategories(
            @PathVariable String userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(defaultValue = "5") int limit) {

        Map<String, BigDecimal> topCategories = analyticsService.getTopSpendingCategories(userId, limit, startDate, endDate);
        return ResponseEntity.ok(topCategories);
    }

    @GetMapping("/anomalies/{userId}")
    public ResponseEntity<List<Transaction>> findSpendingAnomalies(
            @PathVariable String userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        List<Transaction> anomalies = analyticsService.findSpendingAnomalies(userId, startDate, endDate);
        return ResponseEntity.ok(anomalies);
    }

    @GetMapping("/comparison/{userId}")
    public ResponseEntity<Map<String, Object>> compareWithPreviousPeriod(
            @PathVariable String userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        Map<String, Object> comparison = analyticsService.compareWithPreviousPeriod(userId, startDate, endDate);
        return ResponseEntity.ok(comparison);
    }
}
