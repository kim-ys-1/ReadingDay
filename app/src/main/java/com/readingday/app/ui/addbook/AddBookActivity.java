package com.readingday.app.ui.addbook;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.readingday.app.ui.BaseActivity;

import com.readingday.app.R;
import com.readingday.app.data.repository.BookRepository;

public class AddBookActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);
        findViewById(R.id.backButton).setOnClickListener(v -> finish());
        // 상태바, 내비게이션바, 키보드 높이만큼 안쪽 여백
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.addRoot), (v, insets) -> {
            Insets area = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.ime());
            v.setPadding(area.left, area.top, area.right, area.bottom);
            return insets;
        });

        BookRepository repository = new BookRepository(getApplicationContext());
        EditText title = findViewById(R.id.titleInput);
        EditText total = findViewById(R.id.totalInput);
        EditText current = findViewById(R.id.currentInput);

        findViewById(R.id.saveButton).setOnClickListener(button -> {
            button.setEnabled(false); // 두 번 저장 방지
            repository.addBook(title.getText().toString(), number(total), number(current),
                    new BookRepository.Callback() {
                        @Override
                        public void onSuccess() {
                            finish();
                        }

                        @Override
                        public void onError(String message) {
                            button.setEnabled(true);
                            Toast.makeText(AddBookActivity.this, message,
                                    Toast.LENGTH_SHORT).show();
                        }
                    });
        });
    }

    // 비어 있으면 0
    private int number(EditText input) {
        String text = input.getText().toString().trim();
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }
}
