package com.readingday.app.data.repository;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.LiveData;

import com.readingday.app.data.local.AppDatabase;
import com.readingday.app.data.local.Book;
import com.readingday.app.data.local.BookDao;
import com.readingday.app.data.local.ReadingRecord;
import com.readingday.app.data.local.ReadingRecordDao;

import java.time.LocalDate;
import java.util.List;

/** 콘솔의 BookManager 역할. 저장은 Room이 바로 처리한다. */
public class BookRepository {
    public interface Callback {
        void onSuccess();

        void onError(String message);
    }

    private final BookDao bookDao;
    private final ReadingRecordDao recordDao;
    private final Handler main = new Handler(Looper.getMainLooper());

    public BookRepository(Context context) {
        AppDatabase db = AppDatabase.get(context);
        bookDao = db.bookDao();
        recordDao = db.readingRecordDao();
    }

    public LiveData<List<Book>> observeBooks() {
        return bookDao.observeAll();
    }

    public LiveData<Book> observeBook(long id) {
        return bookDao.observeById(id);
    }

    public LiveData<List<ReadingRecord>> observeAllRecords() {
        return recordDao.observeAll();
    }

    public LiveData<List<ReadingRecord>> observeRecords(long bookId) {
        return recordDao.observeByBook(bookId);
    }

    public void addBook(String title, int totalPages, int currentPage, Callback callback) {
        String name = title == null ? "" : title.trim();
        if (name.isEmpty()) {
            callback.onError("제목을 입력하세요.");
            return;
        }
        if (totalPages <= 0 || currentPage < 0 || currentPage > totalPages) {
            callback.onError("페이지 수를 확인하세요.");
            return;
        }
        Book book = new Book();
        book.title = name;
        book.totalPages = totalPages;
        book.currentPage = currentPage;
        book.createdAt = System.currentTimeMillis();
        run(() -> bookDao.insert(book), callback);
    }

    public void updatePage(long bookId, int newPage, LocalDate date, Callback callback) {
        run(() -> bookDao.updatePage(bookId, newPage, date), callback);
    }

    public void deleteBook(Book book, Callback callback) {
        run(() -> bookDao.delete(book), callback);
    }

    // DB 작업은 백그라운드에서, 결과 알림은 화면 스레드에서
    private void run(Runnable work, Callback callback) {
        AppDatabase.IO.execute(() -> {
            try {
                work.run();
                main.post(callback::onSuccess);
            } catch (RuntimeException e) {
                main.post(() -> callback.onError("저장하지 못했습니다."));
            }
        });
    }
}
