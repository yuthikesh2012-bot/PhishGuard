package com.example.phishguard;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;

public class TipsActivity extends AppCompatActivity {
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_tips);

        ((TextView)findViewById(R.id.tipsText)).setText(
            "• Never click unknown links\n• Check sender email\n• Don’t share OTP/password"
        );
    }
}
