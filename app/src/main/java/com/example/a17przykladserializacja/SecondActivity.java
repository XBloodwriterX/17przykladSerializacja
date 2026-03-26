package com.example.a17przykladserializacja;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    @SuppressLint("DefaultLocale")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        Intent receivedIntent = getIntent();
        MyData obj = (MyData) receivedIntent.getSerializableExtra("obj");
        ((TextView)findViewById(R.id.tvData))
            .setText(
                String.format("Nazwa: %s\n" +
                    "Liczba całkowita: %d\n" +
                    "Liczba zmiennoprzecinkowa: %.2f\n" +
                    "Wartość logiczna: %b",
                    obj.getName(),
                    obj.getNumber(),
                    obj.getDecimal(),
                    obj.isFlag())
            );
    }
}