package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnHang = findViewById(R.id.btnManageHang);
        Button btnLaptop = findViewById(R.id.btnManageLaptop);

        btnHang.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, HangSanXuatActivity.class));
        });

        btnLaptop.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, LaptopActivity.class));
        });
    }
}
