package com.readingday.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import com.readingday.app.ui.BaseActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.readingday.app.ui.addbook.AddBookActivity;
import com.readingday.app.ui.bookdetail.BookDetailActivity;
import com.readingday.app.ui.booklist.BookAdapter;
import com.readingday.app.ui.booklist.BookListViewModel;
import com.readingday.app.ui.settings.SettingsActivity;

public class MainActivity extends BaseActivity {
    private BookAdapter adapter;

    @Override
    protected void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        adapter = new BookAdapter(book ->
                startActivity(new Intent(this, BookDetailActivity.class)
                        .putExtra(BookDetailActivity.EXTRA_BOOK_ID, book.id)));
        RecyclerView list = findViewById(R.id.bookList);
        list.setAdapter(adapter);

        BookListViewModel viewModel = new ViewModelProvider(this).get(BookListViewModel.class);
        viewModel.books.observe(this, books -> {
            adapter.setBooks(books);
            findViewById(R.id.emptyText)
                    .setVisibility(books.isEmpty() ? View.VISIBLE : View.GONE);
        });
        findViewById(R.id.settingsButton).setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));
        viewModel.records.observe(this, adapter::setRecords);

        findViewById(R.id.addButton).setOnClickListener(v ->
                startActivity(new Intent(this, AddBookActivity.class)));
    }
}
