package com.readingday.app.data.local;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.time.LocalDate;

@Entity(tableName = "reading_records",
        foreignKeys = @ForeignKey(entity = Book.class,
                parentColumns = "id", childColumns = "bookId",
                onDelete = ForeignKey.CASCADE),
        // 책 한 권당 하루에 기록 한 줄
        indices = @Index(value = {"bookId", "date"}, unique = true))
public class ReadingRecord {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public long bookId;

    @NonNull
    public LocalDate date = LocalDate.now();

    public int pagesRead;
}
