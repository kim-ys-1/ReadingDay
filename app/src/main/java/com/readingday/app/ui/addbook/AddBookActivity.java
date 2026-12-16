package com.readingday.app.ui.addbook;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.readingday.app.R;
import com.readingday.app.data.repository.BookRepository;

public class AddBookActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);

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
