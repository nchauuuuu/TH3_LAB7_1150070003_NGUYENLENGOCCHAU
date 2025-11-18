package com.example.th3_lab7_1150070003_nguyenlengocchau;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class BT2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bt2);

        findViewById(R.id.btnShowToast).setOnClickListener(v -> {
            View layout = getLayoutInflater().inflate(R.layout.toast_custom, null);

            Toast t = new Toast(this);
            t.setView(layout);
            t.setDuration(Toast.LENGTH_SHORT);
            t.show();
        });

        findViewById(R.id.btnShowDialog).setOnClickListener(v -> {

            Dialog dialog = new Dialog(this);
            dialog.setContentView(R.layout.dialog_input);

            EditText edt = dialog.findViewById(R.id.edtInput);
            Button ok = dialog.findViewById(R.id.btnDialogOK);

            ok.setOnClickListener(v2 -> {
                String text = edt.getText().toString().trim();
                if (text.isEmpty()) text = "Bạn chưa nhập gì!";

                Toast.makeText(this, "Bạn nhập: " + text, Toast.LENGTH_LONG).show();
                dialog.dismiss();
            });

            dialog.show();

            dialog.getWindow().setLayout(
                    (int) (getResources().getDisplayMetrics().widthPixels * 0.85),
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
        });

        findViewById(R.id.btnBackHome).setOnClickListener(v -> finish());
    }
}
