package com.example.th3_lab7_1150070003_nguyenlengocchau;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class BT1Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bt1);

        findViewById(R.id.btnPurple).setOnClickListener(v ->
                Toast.makeText(this, "Purple clicked!", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnBlue).setOnClickListener(v ->
                Toast.makeText(this, "Blue clicked!", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnGreen).setOnClickListener(v ->
                Toast.makeText(this, "Green clicked!", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnRed).setOnClickListener(v ->
                Toast.makeText(this, "Red clicked!", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnBackHome).setOnClickListener(v ->
                finish()
        );
    }
}
