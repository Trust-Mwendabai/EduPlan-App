package com.icuzambia.eduplan.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.icuzambia.eduplan.R;
import com.icuzambia.eduplan.model.StudyTip;

import java.util.List;

public class StudyTipsAdapter extends RecyclerView.Adapter<StudyTipsAdapter.StudyTipViewHolder> {

    private List<StudyTip> studyTips;

    public StudyTipsAdapter(List<StudyTip> studyTips) {
        this.studyTips = studyTips;
    }

    @NonNull
    @Override
    public StudyTipViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_study_tip, parent, false);
        return new StudyTipViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudyTipViewHolder holder, int position) {
        StudyTip tip = studyTips.get(position);
        holder.bind(tip);
    }

    @Override
    public int getItemCount() {
        return studyTips.size();
    }

    static class StudyTipViewHolder extends RecyclerView.ViewHolder {
        private TextView tipEmoji;
        private TextView tipTitle;
        private TextView tipDescription;
        private View colorIndicator;

        public StudyTipViewHolder(@NonNull View itemView) {
            super(itemView);
            tipEmoji = itemView.findViewById(R.id.tip_emoji);
            tipTitle = itemView.findViewById(R.id.tip_title);
            tipDescription = itemView.findViewById(R.id.tip_description);
            colorIndicator = itemView.findViewById(R.id.color_indicator);
        }

        public void bind(StudyTip tip) {
            tipEmoji.setText(tip.getTitle().split(" ")[0]);
            tipTitle.setText(tip.getTitle().substring(tip.getTitle().indexOf(" ") + 1));
            tipDescription.setText(tip.getDescription());
            
            // Set background color based on tip color
            try {
                colorIndicator.setBackgroundColor(android.graphics.Color.parseColor(tip.getColor()));
            } catch (Exception e) {
                colorIndicator.setBackgroundColor(itemView.getContext().getResources().getColor(R.color.colorPrimary));
            }
        }
    }
}
