package com.icuzambia.eduplan.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.icuzambia.eduplan.R;
import com.icuzambia.eduplan.model.Exam;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ExamAdapter extends RecyclerView.Adapter<ExamAdapter.ViewHolder> {
    
    private List<Exam> exams;
    private OnExamDeleteListener listener;
    
    public interface OnExamDeleteListener {
        void onExamDelete(Exam exam);
    }
    
    public ExamAdapter(List<Exam> exams, OnExamDeleteListener listener) {
        this.exams = exams;
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_exam, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Exam exam = exams.get(position);
        holder.bind(exam, listener);
    }
    
    @Override
    public int getItemCount() {
        return exams.size();
    }
    
    public static class ViewHolder extends RecyclerView.ViewHolder {
        private TextView examNameTextView;
        private TextView examDateTextView;
        private TextView daysUntilTextView;
        private TextView locationTextView;
        private ImageButton deleteButton;
        
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            examNameTextView = itemView.findViewById(R.id.exam_name);
            examDateTextView = itemView.findViewById(R.id.exam_date);
            daysUntilTextView = itemView.findViewById(R.id.days_until);
            locationTextView = itemView.findViewById(R.id.exam_location);
            deleteButton = itemView.findViewById(R.id.btn_delete_exam);
        }
        
        public void bind(Exam exam, OnExamDeleteListener listener) {
            examNameTextView.setText(exam.name);
            
            SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
            String dateStr = sdf.format(new Date(exam.examDate));
            examDateTextView.setText(dateStr);
            
            String detailedCountdown = exam.getDetailedCountdown();
            daysUntilTextView.setText(detailedCountdown);
            
            // Apply colors based on urgency
            long daysUntil = exam.getDaysUntilExam();
            if (daysUntil < 0) {
                daysUntilTextView.setTextColor(itemView.getContext().getColor(R.color.textColorSecondary));
            } else if (daysUntil == 0) {
                daysUntilTextView.setTextColor(itemView.getContext().getColor(R.color.colorDanger));
            } else if (daysUntil <= 3) {
                daysUntilTextView.setTextColor(itemView.getContext().getColor(R.color.colorWarning));
            } else if (daysUntil <= 7) {
                daysUntilTextView.setTextColor(itemView.getContext().getColor(R.color.colorInfo));
            } else {
                daysUntilTextView.setTextColor(itemView.getContext().getColor(R.color.colorSuccess));
            }
            
            if (exam.location != null && !exam.location.isEmpty()) {
                locationTextView.setText("Location: " + exam.location);
                locationTextView.setVisibility(View.VISIBLE);
            } else {
                locationTextView.setVisibility(View.GONE);
            }
            
            deleteButton.setOnClickListener(v -> listener.onExamDelete(exam));
        }
    }
}
