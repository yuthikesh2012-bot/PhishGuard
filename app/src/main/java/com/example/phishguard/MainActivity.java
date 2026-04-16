package com.example.phishguard;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.analyzeCard).setOnClickListener(v -> startActivity(new Intent(this, AnalyzeActivity.class)));
        findViewById(R.id.tipsCard).setOnClickListener(v -> startActivity(new Intent(this, TipsActivity.class)));
    }
}
