package com.icuzambia.eduplan.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.icuzambia.eduplan.R;
import com.icuzambia.eduplan.model.Subject;

import java.util.List;

public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.ViewHolder> {
    
    private List<Subject> subjects;
    private OnSubjectDeleteListener listener;
    
    public interface OnSubjectDeleteListener {
        void onSubjectDelete(Subject subject);
    }
    
    public SubjectAdapter(List<Subject> subjects, OnSubjectDeleteListener listener) {
        this.subjects = subjects;
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_subject, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Subject subject = subjects.get(position);
        holder.bind(subject, listener);
    }
    
    @Override
    public int getItemCount() {
        return subjects.size();
    }
    
    public static class ViewHolder extends RecyclerView.ViewHolder {
        private TextView subjectNameTextView;
        private Button deleteButton;
        
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            subjectNameTextView = itemView.findViewById(R.id.subject_name);
            deleteButton = itemView.findViewById(R.id.btn_delete_subject);
        }
        
        public void bind(Subject subject, OnSubjectDeleteListener listener) {
            subjectNameTextView.setText(subject.name);
            deleteButton.setOnClickListener(v -> listener.onSubjectDelete(subject));
        }
    }
}
