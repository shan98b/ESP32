package com.machete.circle3d.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.machete.circle3d.FaqItem;
import com.machete.circle3d.R;

import java.util.List;

public class FaqAdapter extends RecyclerView.Adapter<FaqAdapter.ViewHolder> {

    private List<FaqItem> faqItems;
    public FaqAdapter(List<FaqItem> faqItems) {
        this.faqItems = faqItems;
    }
    private int expandedPosition = -1;

    // Constructor, setters...

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_faq, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FaqItem item = faqItems.get(position);
        holder.titleTextView.setText(item.getTitle());
        holder.contentTextView.setText(item.getContent());

        boolean isExpanded = position == expandedPosition;
        holder.contentTextView.setVisibility(isExpanded ? View.VISIBLE : View.GONE);

        holder.itemView.setOnClickListener(v -> {
            if (expandedPosition >= 0) {
                int prevExpandedPosition = expandedPosition;
                notifyItemChanged(prevExpandedPosition);
            }
            expandedPosition = isExpanded ? -1 : position;
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return faqItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView titleTextView;
        TextView contentTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.titleTextView);
            contentTextView = itemView.findViewById(R.id.contentTextView);
        }
    }
}

