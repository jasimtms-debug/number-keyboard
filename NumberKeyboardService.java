// ফাইলের নাম: NumberKeyboardService.java
// Package: com.numberboard.app
// এই file টা: app/src/main/java/com/numberboard/app/NumberKeyboardService.java

package com.numberboard.app;

import android.inputmethodservice.InputMethodService;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class NumberKeyboardService extends InputMethodService {

    private List<String> numberList = new ArrayList<>();
    private int currentIndex = 0;
    private RecyclerView recyclerView;
    private NumberAdapter adapter;
    private TextView statusText;
    private TextView counterText;

    @Override
    public View onCreateInputView() {
        View keyboardView = LayoutInflater.from(this)
                .inflate(R.layout.keyboard_layout, null);

        statusText = keyboardView.findViewById(R.id.statusText);
        counterText = keyboardView.findViewById(R.id.counterText);
        recyclerView = keyboardView.findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        adapter = new NumberAdapter(numberList, this::onNumberClick);
        recyclerView.setAdapter(adapter);

        // Load saved numbers
        loadNumbers();
        updateUI();

        // Edit button - number list পরিবর্তন করতে
        keyboardView.findViewById(R.id.editBtn).setOnClickListener(v -> {
            openNumberEditor();
        });

        // Reset button - আবার শুরু থেকে
        keyboardView.findViewById(R.id.resetBtn).setOnClickListener(v -> {
            currentIndex = 0;
            adapter.setCurrentIndex(currentIndex);
            updateUI();
            Toast.makeText(this, "Reset হয়েছে!", Toast.LENGTH_SHORT).show();
        });

        return keyboardView;
    }

    private void onNumberClick(String number, int index) {
        // App এ type করবে
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) {
            // আগের সব clear করে নতুন number দেবে
            ic.deleteSurroundingText(100, 0);
            ic.commitText(number, 1);

            // পরের নম্বরে move করবে
            currentIndex = index + 1;
            if (currentIndex >= numberList.size()) {
                currentIndex = numberList.size();
                statusText.setText("✅ সব শেষ! Reset করুন");
            }
            adapter.setCurrentIndex(currentIndex);
            updateUI();

            Toast.makeText(this, "✅ " + number + " — পেস্ট হয়েছে!", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadNumbers() {
        // SharedPreferences থেকে numbers load করবে
        android.content.SharedPreferences prefs =
                getSharedPreferences("numbers", MODE_PRIVATE);
        String saved = prefs.getString("numberList", "");
        numberList.clear();
        if (!saved.isEmpty()) {
            String[] parts = saved.split("\n");
            for (String p : parts) {
                if (!p.trim().isEmpty()) {
                    numberList.add(p.trim());
                }
            }
        }
        currentIndex = prefs.getInt("currentIndex", 0);
    }

    private void updateUI() {
        if (numberList.isEmpty()) {
            statusText.setText("📝 Edit চাপুন এবং নম্বর যোগ করুন");
            counterText.setText("০/০");
        } else {
            int remaining = numberList.size() - currentIndex;
            counterText.setText(currentIndex + "/" + numberList.size());
            if (currentIndex < numberList.size()) {
                statusText.setText("👆 নম্বরে tap করুন → auto paste হবে");
            } else {
                statusText.setText("✅ সব শেষ! Reset করুন");
            }
        }
        adapter.setCurrentIndex(currentIndex);
        // Current item এ scroll করবে
        if (currentIndex < numberList.size()) {
            recyclerView.scrollToPosition(currentIndex);
        }
    }

    private void openNumberEditor() {
        // Settings activity খুলবে
        android.content.Intent intent = new android.content.Intent(this, NumberEditorActivity.class);
        intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }

    @Override
    public void onStartInput(android.view.inputmethod.EditorInfo attribute, boolean restarting) {
        super.onStartInput(attribute, restarting);
        loadNumbers();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
            updateUI();
        }
    }
}
