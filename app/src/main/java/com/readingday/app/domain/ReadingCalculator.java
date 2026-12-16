package com.readingday.app.domain;

import com.readingday.app.data.local.ReadingRecord;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public final class ReadingCalculator {
    private static final int WINDOW = 7;

    private ReadingCalculator() {
    }

    /** 최근 7일 합계 / (첫 기록일부터 오늘까지의 일수, 최대 7) */
    public static double averagePages(List<ReadingRecord> records, LocalDate today) {
        LocalDate from = today.minusDays(WINDOW - 1);
        LocalDate first = null;
        int sum = 0;
        for (ReadingRecord r : records) {
            if (r.date.isAfter(today)) continue;
            if (first == null || r.date.isBefore(first)) first = r.date;
            if (!r.date.isBefore(from)) sum += r.pagesRead;
        }
        if (first == null) return 0;
        long days = Math.min(WINDOW, ChronoUnit.DAYS.between(first, today) + 1);
        return sum / (double) days;
    }

    /** 0: 완독, -1: 계산 불가, 그 외: 남은 일수 */
    public static int daysToFinish(int totalPages, int currentPage,
                                   List<ReadingRecord> records, LocalDate today) {
        int left = totalPages - currentPage;
        if (left <= 0) return 0;
        double average = averagePages(records, today);
        if (average <= 0) return -1;
        return (int) Math.ceil(left / average);
    }
}
