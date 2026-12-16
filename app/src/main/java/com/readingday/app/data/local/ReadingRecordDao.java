package com.readingday.app.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ReadingRecordDao {
    @Query("SELECT * FROM reading_records")
    LiveData<List<ReadingRecord>> observeAll();

    @Query("SELECT * FROM reading_records WHERE bookId = :bookId ORDER BY date DESC")
    LiveData<List<ReadingRecord>> observeByBook(long bookId);
}
