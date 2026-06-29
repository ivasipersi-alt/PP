package com.example.pp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class NewsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_news);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.recycler_news);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<String> newsTitles = Arrays.asList(
                "Благоустройство центрального парка завершено",
                "Новое оборудование для городских больниц",
                "Встреча главы города с жителями поселка Бабанаково",
                "План культурных мероприятий на выходные",
                "Ремонт дорог в квартале Сосновый"
        );

        recyclerView.setAdapter(new NewsAdapter(newsTitles));
    }

    private static class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.ViewHolder> {
        private final List<String> titles;

        NewsAdapter(List<String> titles) {
            this.titles = titles;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_news, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            holder.title.setText(titles.get(position));
            holder.date.setText("22.06.2026");
        }

        @Override
        public int getItemCount() {
            return titles.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            TextView title, date;

            ViewHolder(View itemView) {
                super(itemView);
                title = itemView.findViewById(R.id.news_title);
                date = itemView.findViewById(R.id.news_date);
            }
        }
    }
}