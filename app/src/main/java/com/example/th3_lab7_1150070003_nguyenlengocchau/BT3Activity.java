package com.example.th3_lab7_1150070003_nguyenlengocchau;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class BT3Activity extends AppCompatActivity {

    SeekBar seekR, seekG, seekB;
    TextView txtR, txtG, txtB, txtCMY;
    View viewColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bt3);

        seekR = findViewById(R.id.seekR);
        seekG = findViewById(R.id.seekG);
        seekB = findViewById(R.id.seekB);

        txtR = findViewById(R.id.txtR);
        txtG = findViewById(R.id.txtG);
        txtB = findViewById(R.id.txtB);
        txtCMY = findViewById(R.id.txtCMY);

        viewColor = findViewById(R.id.viewColor);

        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int value, boolean b) {
                updateColor();
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        };

        seekR.setOnSeekBarChangeListener(listener);
        seekG.setOnSeekBarChangeListener(listener);
        seekB.setOnSeekBarChangeListener(listener);

        findViewById(R.id.btnBackHome).setOnClickListener(v -> finish());
    }

    private void updateColor() {
        int r = seekR.getProgress();
        int g = seekG.getProgress();
        int b = seekB.getProgress();

        txtR.setText("R = " + r);
        txtG.setText("G = " + g);
        txtB.setText("B = " + b);

        // Công thức CMY
        int c = 255 - r;
        int m = 255 - g;
        int y = 255 - b;

        txtCMY.setText("CMY = (" + c + ", " + m + ", " + y + ")");

        viewColor.setBackgroundColor(Color.rgb(r, g, b));
    }
}
