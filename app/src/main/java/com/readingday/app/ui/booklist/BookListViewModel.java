package com.readingday.app.ui.booklist;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.readingday.app.data.local.Book;
import com.readingday.app.data.local.ReadingRecord;
import com.readingday.app.data.repository.BookRepository;

import java.util.List;

public class BookListViewModel extends AndroidViewModel {
    private final BookRepository repository;
    public final LiveData<List<Book>> books;

    public final LiveData<List<ReadingRecord>> records;

    public BookListViewModel(@NonNull Application application) {
        super(application);
        repository = new BookRepository(application);
        books = repository.observeBooks();
        records = repository.observeAllRecords();
    }
}
