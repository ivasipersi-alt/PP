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

public class StructureActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_structure);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.recycler_structure);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<StructureItem> items = Arrays.asList(
            new StructureItem("Глава города", "Алексеев Сергей Игоревич", "Осуществляет общее руководство деятельностью Администрации Беловского городского округа."),
            new StructureItem("Управление земельных отношений", "Комитет по управлению имуществом", "Занимается управлением земельными ресурсами и муниципальной собственностью города."),
            new StructureItem("ЖКХ и дорожный комплекс", "Управление ЖКХ", "Координация работы коммунальных служб, ремонт дорог и благоустройство территорий."),
            new StructureItem("Образование", "Управление образования", "Организация учебного процесса в школах и детских садах, молодежная политика."),
            new StructureItem("Социальная защита", "Комитет социальной защиты", "Поддержка малоимущих семей, ветеранов и инвалидов, предоставление льгот.")
        );

        recyclerView.setAdapter(new StructureAdapter(items));
    }

    private static class StructureItem {
        String title, subtitle, description;
        StructureItem(String title, String subtitle, String description) {
            this.title = title;
            this.subtitle = subtitle;
            this.description = description;
        }
    }

    private class StructureAdapter extends RecyclerView.Adapter<StructureAdapter.ViewHolder> {
        private final List<StructureItem> items;
        StructureAdapter(List<StructureItem> items) { this.items = items; }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_news, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            StructureItem item = items.get(position);
            holder.title.setText(item.title);
            holder.subtitle.setText(item.subtitle);
            holder.itemView.setOnClickListener(v -> {
                new AlertDialog.Builder(StructureActivity.this)
                    .setTitle(item.title)
                    .setMessage(item.description)
                    .setPositiveButton("ОК", null)
                    .show();
            });
        }

        @Override
        public int getItemCount() { return items.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView title, subtitle;
            ViewHolder(View itemView) {
                super(itemView);
                title = itemView.findViewById(R.id.news_title);
                subtitle = itemView.findViewById(R.id.news_preview);
                itemView.findViewById(R.id.news_date).setVisibility(View.GONE);
            }
        }
    }
}