package com.readingday.app.data.local;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "books")
public class Book {
    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull
    public String title = "";

    public int totalPages;
    public int currentPage;
    public long createdAt;
}
