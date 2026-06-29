package com.example.pp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;

public class ServicesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_services);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.recycler_services);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<ServiceItem> items = Arrays.asList(
            new ServiceItem("Выдача разрешений на строительство", "Градостроительство", "Услуга по предоставлению разрешения на возведение объектов капитального строительства."),
            new ServiceItem("Прием в детские сады", "Образование", "Постановка на учет и зачисление детей в муниципальные образовательные организации."),
            new ServiceItem("Предоставление жилья", "Жилищные вопросы", "Учет граждан в качестве нуждающихся в жилых помещениях и распределение жилого фонда."),
            new ServiceItem("Социальная поддержка", "Соцзащита", "Назначение и выплата пособий, компенсаций и предоставление льгот отдельным категориям граждан."),
            new ServiceItem("МФЦ 'Мои Документы'", "Административные услуги", "Централизованный прием документов для предоставления государственных и муниципальных услуг.")
        );

        recyclerView.setAdapter(new ServiceAdapter(items));
    }

    private static class ServiceItem {
        String title, category, description;
        ServiceItem(String title, String category, String description) {
            this.title = title;
            this.category = category;
            this.description = description;
        }
    }

    private class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ViewHolder> {
        private final List<ServiceItem> items;
        ServiceAdapter(List<ServiceItem> items) { this.items = items; }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_news, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            ServiceItem item = items.get(position);
            holder.title.setText(item.title);
            holder.category.setText(item.category);
            holder.itemView.setOnClickListener(v -> {
                new AlertDialog.Builder(ServicesActivity.this)
                    .setTitle(item.title)
                    .setMessage(item.description)
                    .setPositiveButton("ОК", null)
                    .show();
            });
        }

        @Override
        public int getItemCount() { return items.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView title, category;
            ViewHolder(View itemView) {
                super(itemView);
                title = itemView.findViewById(R.id.news_title);
                category = itemView.findViewById(R.id.news_preview);
                itemView.findViewById(R.id.news_date).setVisibility(View.GONE);
            }
        }
    }
}