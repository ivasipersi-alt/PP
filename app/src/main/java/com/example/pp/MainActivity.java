package com.example.pp;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            return insets;
        });

        setupGridMenu();
        setupBottomNavigation();
    }

    private void setupGridMenu() {
        // Новости
        findViewById(R.id.card_news).setOnClickListener(v -> 
            startActivity(new Intent(this, NewsActivity.class)));

        // Структура
        findViewById(R.id.card_structure).setOnClickListener(v -> 
            startActivity(new Intent(this, StructureActivity.class)));

        // Документы
        findViewById(R.id.card_docs).setOnClickListener(v -> 
            startActivity(new Intent(this, DocumentsActivity.class)));

        // Услуги
        findViewById(R.id.card_services).setOnClickListener(v -> 
            startActivity(new Intent(this, ServicesActivity.class)));

        // Интернет-приемная
        findViewById(R.id.card_appeals).setOnClickListener(v -> 
            startActivity(new Intent(this, AppealsActivity.class)));
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_news) {
                startActivity(new Intent(this, NewsActivity.class));
                return true;
            } else if (id == R.id.nav_contacts) {
                startActivity(new Intent(this, AboutActivity.class));
                return true;
            }
            return false;
        });
    }
}