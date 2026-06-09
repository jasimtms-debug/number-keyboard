// ফাইলের নাম: NumberEditorActivity.java
// এই file টা: app/src/main/java/com/numberboard/app/NumberEditorActivity.java

package com.numberboard.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class NumberEditorActivity extends AppCompatActivity {

    private EditText numbersEditText;
    private TextView countText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editor);

        numbersEditText = findViewById(R.id.numbersEditText);
        countText = findViewById(R.id.countText);
        Button saveBtn = findViewById(R.id.saveBtn);
        Button clearBtn = findViewById(R.id.clearBtn);

        // Load existing numbers
        android.content.SharedPreferences prefs =
                getSharedPreferences("numbers", MODE_PRIVATE);
        String saved = prefs.getString("numberList", "");
        numbersEditText.setText(saved);
        updateCount(saved);

        // Count update on text change
        numbersEditText.addTextChangedListener(new android.text.TextWatcher() {
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            public void afterTextChanged(android.text.Editable s) {
                updateCount(s.toString());
            }
        });

        saveBtn.setOnClickListener(v -> {
            String text = numbersEditText.getText().toString().trim();
            // Normalize - comma বা tab দিয়ে দিলেও newline এ convert করবে
            text = text.replaceAll("[,;\t]+", "\n").trim();

            android.content.SharedPreferences.Editor editor = prefs.edit();
            editor.putString("numberList", text);
            editor.putInt("currentIndex", 0); // Reset index
            editor.apply();

            Toast.makeText(this, "✅ সেভ হয়েছে! Keyboard এ দেখুন", Toast.LENGTH_SHORT).show();
            finish();
        });

        clearBtn.setOnClickListener(v -> {
            numbersEditText.setText("");
            android.content.SharedPreferences.Editor editor = prefs.edit();
            editor.clear();
            editor.apply();
            Toast.makeText(this, "Clear হয়েছে!", Toast.LENGTH_SHORT).show();
        });
    }

    private void updateCount(String text) {
        if (text.trim().isEmpty()) {
            countText.setText("০টি নম্বর");
            return;
        }
        String[] parts = text.trim().split("[\n,;]+");
        int count = 0;
        for (String p : parts) {
            if (!p.trim().isEmpty()) count++;
        }
        countText.setText(count + "টি নম্বর");
    }
}
