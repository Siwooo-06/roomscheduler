package com.example.roomscheduler;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Select_floor extends AppCompatActivity implements View.OnClickListener{


    Button btnground, btnsecond, btnthird, btnfourth, btnfifth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_floor);

        btnground = findViewById(R.id.btnground);
        btnsecond = findViewById(R.id.btnsecond);
        btnthird= findViewById(R.id.btnthird);
        btnfourth = findViewById(R.id.btnfourth);
        btnfifth = findViewById(R.id.btnfifth);

        btnground.setOnClickListener(this);
        btnsecond.setOnClickListener(this);
        btnthird.setOnClickListener(this);
        btnfourth.setOnClickListener(this);
        btnfifth.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        Intent intent;
        int id = v.getId();

        if (id == R.id.btnground) {
            intent = new Intent(Select_floor.this, ground.class);
            startActivity(intent);
        } else if (id == R.id.btnsecond) {
            intent = new Intent(Select_floor.this, second.class);
            startActivity(intent);
        } else if (id == R.id.btnthird) {
            intent = new Intent(Select_floor.this, third.class);
            startActivity(intent);
        } else if (id == R.id.btnfourth) {
            intent = new Intent(Select_floor.this, fourth.class);
            startActivity(intent);
        } else if (id == R.id.btnfifth) {
            intent = new Intent(Select_floor.this, fifth.class);
            startActivity(intent);
        }
    }
    }
