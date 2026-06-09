// ফাইলের নাম: NumberAdapter.java
// এই file টা: app/src/main/java/com/numberboard/app/NumberAdapter.java

package com.numberboard.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NumberAdapter extends RecyclerView.Adapter<NumberAdapter.ViewHolder> {

    public interface OnNumberClick {
        void onClick(String number, int index);
    }

    private List<String> numbers;
    private OnNumberClick listener;
    private int currentIndex = 0;

    public NumberAdapter(List<String> numbers, OnNumberClick listener) {
        this.numbers = numbers;
        this.listener = listener;
    }

    public void setCurrentIndex(int index) {
        this.currentIndex = index;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.number_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String number = numbers.get(position);
        holder.numberText.setText(number);
        holder.indexText.setText(String.valueOf(position + 1));

        // Styling based on state
        if (position < currentIndex) {
            // Done
            holder.itemView.setBackgroundResource(R.drawable.bg_done);
            holder.numberText.setAlpha(0.4f);
            holder.doneIcon.setVisibility(View.VISIBLE);
            holder.itemView.setOnClickListener(null);
        } else if (position == currentIndex) {
            // Current - active
            holder.itemView.setBackgroundResource(R.drawable.bg_active);
            holder.numberText.setAlpha(1f);
            holder.doneIcon.setVisibility(View.GONE);
            holder.itemView.setOnClickListener(v -> listener.onClick(number, position));
        } else {
            // Upcoming
            holder.itemView.setBackgroundResource(R.drawable.bg_normal);
            holder.numberText.setAlpha(0.7f);
            holder.doneIcon.setVisibility(View.GONE);
            holder.itemView.setOnClickListener(v -> listener.onClick(number, position));
        }
    }

    @Override
    public int getItemCount() {
        return numbers.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView numberText, indexText, doneIcon;

        ViewHolder(View itemView) {
            super(itemView);
            numberText = itemView.findViewById(R.id.numberText);
            indexText = itemView.findViewById(R.id.indexText);
            doneIcon = itemView.findViewById(R.id.doneIcon);
        }
    }
}
