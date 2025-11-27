package com.icuzambia.eduplan.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.icuzambia.eduplan.R;
import com.icuzambia.eduplan.model.Assignment;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AssignmentAdapter extends RecyclerView.Adapter<AssignmentAdapter.ViewHolder> {
    
    private List<Assignment> assignments;
    private OnAssignmentClickListener clickListener;
    private OnAssignmentDeleteListener deleteListener;
    
    public interface OnAssignmentClickListener {
        void onAssignmentClick(Assignment assignment);
    }
    
    public interface OnAssignmentDeleteListener {
        void onAssignmentDelete(Assignment assignment);
    }
    
    public AssignmentAdapter(List<Assignment> assignments, OnAssignmentClickListener clickListener,
                             OnAssignmentDeleteListener deleteListener) {
        this.assignments = assignments;
        this.clickListener = clickListener;
        this.deleteListener = deleteListener;
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_assignment, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Assignment assignment = assignments.get(position);
        holder.bind(assignment, clickListener, deleteListener);
    }
    
    @Override
    public int getItemCount() {
        return assignments.size();
    }
    
    public static class ViewHolder extends RecyclerView.ViewHolder {
        private TextView titleTextView;
        private TextView dueDateTextView;
        private TextView daysUntilTextView;
        private CheckBox completedCheckBox;
        private ImageButton deleteButton;
        
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.assignment_title);
            dueDateTextView = itemView.findViewById(R.id.assignment_due_date);
            daysUntilTextView = itemView.findViewById(R.id.days_until_due);
            completedCheckBox = itemView.findViewById(R.id.assignment_completed);
            deleteButton = itemView.findViewById(R.id.btn_delete_assignment);
        }
        
        public void bind(Assignment assignment, OnAssignmentClickListener clickListener,
                        OnAssignmentDeleteListener deleteListener) {
            titleTextView.setText(assignment.title);
            
            SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
            String dateStr = sdf.format(new Date(assignment.dueDate));
            dueDateTextView.setText(dateStr);
            
            String detailedCountdown = assignment.getDetailedCountdown();
            daysUntilTextView.setText(detailedCountdown);
            
            // Apply colors based on urgency
            long daysUntil = assignment.getDaysUntilDue();
            if (assignment.isOverdue()) {
                daysUntilTextView.setTextColor(itemView.getContext().getColor(R.color.colorDanger));
            } else if (daysUntil == 0) {
                daysUntilTextView.setTextColor(itemView.getContext().getColor(R.color.colorDanger));
            } else if (daysUntil <= 3) {
                daysUntilTextView.setTextColor(itemView.getContext().getColor(R.color.colorWarning));
            } else if (daysUntil <= 7) {
                daysUntilTextView.setTextColor(itemView.getContext().getColor(R.color.colorInfo));
            } else {
                daysUntilTextView.setTextColor(itemView.getContext().getColor(R.color.colorSuccess));
            }
            
            completedCheckBox.setChecked(assignment.completed);
            completedCheckBox.setOnClickListener(v -> clickListener.onAssignmentClick(assignment));
            
            deleteButton.setOnClickListener(v -> deleteListener.onAssignmentDelete(assignment));
        }
    }
}
