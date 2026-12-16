package com.readingday.app.data.local;

import androidx.room.TypeConverter;

import java.time.LocalDate;

public class DateConverter {
    @TypeConverter
    public static String fromDate(LocalDate date) {
        return date == null ? null : date.toString(); // yyyy-MM-dd
    }

    @TypeConverter
    public static LocalDate toDate(String value) {
        return value == null ? null : LocalDate.parse(value);
    }
}
