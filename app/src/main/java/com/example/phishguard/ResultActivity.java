package com.example.phishguard;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_result);

        String res = getIntent().getStringExtra("result");
        ((TextView)findViewById(R.id.resultText)).setText("Result: " + res);
    }
}
