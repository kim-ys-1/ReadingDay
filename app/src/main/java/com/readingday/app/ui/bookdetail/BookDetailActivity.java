package com.readingday.app.ui.bookdetail;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import com.readingday.app.ui.BaseActivity;

import com.readingday.app.R;
import com.readingday.app.data.local.Book;
import com.readingday.app.data.local.ReadingRecord;
import com.readingday.app.data.repository.BookRepository;
import com.readingday.app.domain.ReadingCalculator;
import com.readingday.app.ui.booklist.WaveLayout;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookDetailActivity extends BaseActivity {
    public static final String EXTRA_BOOK_ID = "bookId";

    private Book book;
    private List<ReadingRecord> records = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        long id = getIntent().getLongExtra(EXTRA_BOOK_ID, -1);
        BookRepository repository = new BookRepository(getApplicationContext());

        repository.observeBook(id).observe(this, value -> {
            if (value == null) { // 삭제됨
                finish();
                return;
            }
            book = value;
            render();
        });
        repository.observeRecords(id).observe(this, value -> {
            records = value;
            render();
        });

        findViewById(R.id.backButton).setOnClickListener(v -> finish());

        EditText input = findViewById(R.id.pageInput);
        // 읽은 만큼 더하기
        findViewById(R.id.updateButton).setOnClickListener(v -> {
            if (book == null) return;
            int read = number(input);
            int left = book.totalPages - book.currentPage;
            if (left == 0) {
                toast("이미 완독한 책이에요.");
            } else if (read < 1 || read > left) {
                toast("1 ~ " + left + " 사이로 입력하세요.");
            } else {
                input.setText("");
                repository.updatePage(book.id, book.currentPage + read,
                        LocalDate.now(), callback());
            }
        });
        // 잘못 입력했을 때 현재 페이지 직접 수정
        findViewById(R.id.setButton).setOnClickListener(v -> {
            if (book == null) return;
            int page = number(input);
            if (page < 0 || page > book.totalPages) {
                toast("0 ~ " + book.totalPages + " 사이로 입력하세요.");
                return;
            }
            input.setText("");
            repository.updatePage(book.id, page, LocalDate.now(), callback());
        });

        findViewById(R.id.deleteButton).setOnClickListener(v -> {
            if (book == null) return;
            new AlertDialog.Builder(this)
                    .setMessage("책과 독서 기록을 삭제할까요?")
                    .setNegativeButton("취소", null)
                    .setPositiveButton("삭제", (dialog, which) ->
                            repository.deleteBook(book, callback()))
                    .show();
        });
    }

    // 비어 있으면 -1
    private int number(EditText input) {
        String text = input.getText().toString().trim();
        return text.isEmpty() ? -1 : Integer.parseInt(text);
    }

    private void render() {
        if (book == null) return;
        float progress = book.totalPages > 0 ? book.currentPage / (float) book.totalPages : 0f;
        ((WaveLayout) findViewById(R.id.wave)).setProgress(progress);
        text(R.id.title, book.title);
        text(R.id.percent, (int) (progress * 100) + "%");
        text(R.id.pages, book.currentPage + " / " + book.totalPages + " 페이지");

        int days = ReadingCalculator.daysToFinish(
                book.totalPages, book.currentPage, records, LocalDate.now());
        text(R.id.estimate, days == 0 ? "완독"
                : days < 0 ? "최근 기록이 없어 완독일을 계산할 수 없어요"
                : "완독까지 약 " + days + "일");

        StringBuilder lines = new StringBuilder();
        for (ReadingRecord r : records) {
            lines.append(r.date).append("   ").append(r.pagesRead).append("쪽\n");
        }
        text(R.id.records, lines.length() == 0 ? "아직 기록이 없어요" : lines.toString());
    }

    private void text(int id, String value) {
        ((TextView) findViewById(id)).setText(value);
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private BookRepository.Callback callback() {
        return new BookRepository.Callback() {
            @Override
            public void onSuccess() {
            }

            @Override
            public void onError(String message) {
                toast(message);
            }
        };
    }
}
