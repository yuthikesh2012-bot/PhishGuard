package com.example.phishguard;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.*;

public class AnalyzeActivity extends AppCompatActivity {

    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_analyze);

        EditText input = findViewById(R.id.emailInput);
        Button btn = findViewById(R.id.analyzeBtn);

        btn.setOnClickListener(v -> {
            String res = DetectionEngine.analyzeEmail(input.getText().toString());
            Intent i = new Intent(this, ResultActivity.class);
            i.putExtra("result", res);
            startActivity(i);
        });
    }
}
