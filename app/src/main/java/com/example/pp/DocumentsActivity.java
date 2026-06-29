package com.example.pp;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class DocumentsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_documents);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        findViewById(R.id.card_ustav).setOnClickListener(v -> showDocInfo(
            "Устав города Белово",
            "Устав является основным нормативным правовым актом города Белово, устанавливающим систему органов местного самоуправления, правовые, экономические и финансовые основы местного самоуправления."
        ));

        findViewById(R.id.card_postanov).setOnClickListener(v -> showDocInfo(
            "Постановления администрации",
            "Нормативные и распорядительные акты, издаваемые главой города по вопросам местного значения и для организации работы администрации."
        ));

        findViewById(R.id.card_sovet).setOnClickListener(v -> showDocInfo(
            "Решения Совета депутатов",
            "Акты, принимаемые представительным органом города по вопросам, отнесенным к его компетенции федеральными законами и Уставом города."
        ));
    }

    private void showDocInfo(String title, String message) {
        new AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("Скачать", (dialog, which) -> 
                Toast.makeText(this, "Файл будет загружен в память устройства", Toast.LENGTH_SHORT).show())
            .setNegativeButton("Закрыть", null)
            .show();
    }
}