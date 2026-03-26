package com.example.a17przykladserializacja;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnTransfer).setOnClickListener(v -> {
            Intent intent = new Intent(this, SecondActivity.class);

            intent.putExtra("obj", new MyData("Antek", 48, 3.14, true));

            startActivity(intent);
        });
    }
}