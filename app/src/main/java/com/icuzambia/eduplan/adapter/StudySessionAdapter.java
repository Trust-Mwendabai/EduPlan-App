package com.icuzambia.eduplan.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.icuzambia.eduplan.R;
import com.icuzambia.eduplan.model.StudySession;

import java.util.List;

public class StudySessionAdapter extends RecyclerView.Adapter<StudySessionAdapter.ViewHolder> {
    
    private List<StudySession> sessions;
    private OnSessionClickListener listener;
    
    public interface OnSessionClickListener {
        void onSessionClick(StudySession session);
    }
    
    public StudySessionAdapter(List<StudySession> sessions, OnSessionClickListener listener) {
        this.sessions = sessions;
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_study_session, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        StudySession session = sessions.get(position);
        holder.bind(session, listener);
    }
    
    @Override
    public int getItemCount() {
        return sessions.size();
    }
    
    public static class ViewHolder extends RecyclerView.ViewHolder {
        private TextView dayTextView;
        private TextView timeTextView;
        private TextView durationTextView;
        private CheckBox completedCheckBox;
        
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            dayTextView = itemView.findViewById(R.id.session_day);
            timeTextView = itemView.findViewById(R.id.session_time);
            durationTextView = itemView.findViewById(R.id.session_duration);
            completedCheckBox = itemView.findViewById(R.id.session_completed);
        }
        
        public void bind(StudySession session, OnSessionClickListener listener) {
            dayTextView.setText(session.dayOfWeek);
            timeTextView.setText(session.startTime + " - " + session.endTime);
            durationTextView.setText(session.durationMinutes + " min");
            completedCheckBox.setChecked(session.completed);
            
            completedCheckBox.setOnClickListener(v -> listener.onSessionClick(session));
        }
    }
}
