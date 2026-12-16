package com.readingday.app.ui.booklist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.readingday.app.R;
import com.readingday.app.data.local.Book;
import com.readingday.app.data.local.ReadingRecord;
import com.readingday.app.domain.ReadingCalculator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.Holder> {
    public interface OnBookClick {
        void onClick(Book book);
    }

    private final List<Book> books = new ArrayList<>();
    private final OnBookClick listener;
    private List<ReadingRecord> records = new ArrayList<>();

    public BookAdapter(OnBookClick listener) {
        this.listener = listener;
    }

    public void setBooks(List<Book> newBooks) {
        books.clear();
        books.addAll(newBooks);
        notifyDataSetChanged();
    }

    public void setRecords(List<ReadingRecord> newRecords) {
        records = newRecords;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Book book = books.get(position);
        int percent = book.totalPages > 0
                ? (int) (book.currentPage * 100L / book.totalPages) : 0;
        holder.itemView.setOnClickListener(v -> listener.onClick(book));
        holder.wave.setProgress(book.totalPages > 0
                ? book.currentPage / (float) book.totalPages : 0f);
        List<ReadingRecord> own = new ArrayList<>();
        for (ReadingRecord r : records) {
            if (r.bookId == book.id) own.add(r);
        }
        int days = ReadingCalculator.daysToFinish(
                book.totalPages, book.currentPage, own, LocalDate.now());
        holder.estimate.setVisibility(View.VISIBLE);
        holder.estimate.setText(days == 0 ? "완독"
                : days < 0 ? "완독일 계산 불가" : "완독까지 약 " + days + "일");
        holder.title.setText(book.title);
        holder.percent.setText(percent + "%");
        holder.pages.setText(book.currentPage + " / " + book.totalPages + " 페이지");
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final TextView title, percent, pages, estimate;

        final WaveLayout wave;

        Holder(View view) {
            super(view);
            wave = view.findViewById(R.id.wave);
            estimate = view.findViewById(R.id.cardEstimate);
            title = view.findViewById(R.id.title);
            percent = view.findViewById(R.id.percent);
            pages = view.findViewById(R.id.pages);
        }
    }
}
