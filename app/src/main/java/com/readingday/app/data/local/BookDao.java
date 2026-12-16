package com.readingday.app.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import java.time.LocalDate;
import java.util.List;

@Dao
public abstract class BookDao {
    @Insert
    public abstract long insert(Book book);

    @Update
    public abstract void update(Book book);

    @Delete
    public abstract void delete(Book book);

    @Query("SELECT * FROM books ORDER BY createdAt DESC")
    public abstract LiveData<List<Book>> observeAll();

    @Query("SELECT * FROM books WHERE id = :id")
    public abstract LiveData<Book> observeById(long id);

    @Query("SELECT * FROM books WHERE id = :id")
    abstract Book findById(long id);

    @Query("SELECT * FROM reading_records WHERE bookId = :bookId AND date = :date")
    abstract ReadingRecord findRecord(long bookId, LocalDate date);

    @Insert
    abstract void insertRecord(ReadingRecord record);

    @Update
    abstract void updateRecord(ReadingRecord record);

    @Delete
    abstract void deleteRecord(ReadingRecord record);

    /** 현재 페이지를 바꾸고, 차이만큼 해당 날짜 기록에 누적 */
    @Transaction
    public void updatePage(long bookId, int newPage, LocalDate date) {
        Book book = findById(bookId);
        if (book == null || newPage < 0 || newPage > book.totalPages) {
            throw new IllegalArgumentException("잘못된 책 또는 페이지");
        }
        int diff = newPage - book.currentPage;
        book.currentPage = newPage;
        update(book);

        ReadingRecord record = findRecord(bookId, date);
        if (record == null) {
            if (diff > 0) {
                record = new ReadingRecord();
                record.bookId = bookId;
                record.date = date;
                record.pagesRead = diff;
                insertRecord(record);
            }
            return;
        }
        // 페이지를 낮추면(정정) 그날 기록에서 차감
        record.pagesRead += diff;
        if (record.pagesRead > 0) updateRecord(record);
        else deleteRecord(record);
    }
}
