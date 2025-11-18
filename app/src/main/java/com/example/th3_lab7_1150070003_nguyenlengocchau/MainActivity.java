package com.example.th3_lab7_1150070003_nguyenlengocchau;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button bt1 = findViewById(R.id.btnBT1);
        Button bt2 = findViewById(R.id.btnBT2);
        Button bt3 = findViewById(R.id.btnBT3);

        bt1.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, BT1Activity.class)));

        bt2.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, BT2Activity.class)));

        bt3.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, BT3Activity.class)));
    }
}
