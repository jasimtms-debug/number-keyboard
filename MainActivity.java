// ফাইলের নাম: MainActivity.java
// এই file টা: app/src/main/java/com/numberboard/app/MainActivity.java

package com.numberboard.app;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button addNumbersBtn = findViewById(R.id.addNumbersBtn);
        Button enableKeyboardBtn = findViewById(R.id.enableKeyboardBtn);
        Button selectKeyboardBtn = findViewById(R.id.selectKeyboardBtn);

        // নম্বর যোগ করুন
        addNumbersBtn.setOnClickListener(v -> {
            startActivity(new Intent(this, NumberEditorActivity.class));
        });

        // Keyboard enable করুন (Settings এ নিয়ে যাবে)
        enableKeyboardBtn.setOnClickListener(v -> {
            startActivity(new Intent(Settings.ACTION_INPUT_METHOD_SETTINGS));
            Toast.makeText(this,
                "'নম্বর কীবোর্ড' enable করুন",
                Toast.LENGTH_LONG).show();
        });

        // Keyboard select করুন
        selectKeyboardBtn.setOnClickListener(v -> {
            android.view.inputmethod.InputMethodManager imm =
                    (android.view.inputmethod.InputMethodManager)
                            getSystemService(INPUT_METHOD_SERVICE);
            imm.showInputMethodPicker();
        });
    }
}
