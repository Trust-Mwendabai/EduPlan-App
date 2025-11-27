package com.icuzambia.eduplan.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.icuzambia.eduplan.R;
import com.icuzambia.eduplan.model.StudyTip;

import java.util.ArrayList;
import java.util.List;

public class StudyTipsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private StudyTipsAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_study_tips);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Study Tips");
        }

        setupRecyclerView();
    }

    private void setupRecyclerView() {
        recyclerView = findViewById(R.id.study_tips_recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        List<StudyTip> tips = generateStudyTips();
        adapter = new StudyTipsAdapter(tips);
        recyclerView.setAdapter(adapter);
    }

    private List<StudyTip> generateStudyTips() {
        List<StudyTip> tips = new ArrayList<>();
        
        tips.add(new StudyTip(
            "🎯 Set Clear Goals",
            "Break down large topics into smaller, manageable goals. Set specific objectives for each study session.",
            "goal_setting",
            "#FF6B6B"
        ));
        
        tips.add(new StudyTip(
            "⏰ Use Pomodoro Technique",
            "Study for 25 minutes, then take a 5-minute break. After 4 sessions, take a longer 15-30 minute break.",
            "timer",
            "#4ECDC4"
        ));
        
        tips.add(new StudyTip(
            "📚 Active Recall",
            "Test yourself regularly instead of just re-reading. Use flashcards, practice questions, or teach concepts to others.",
            "brain",
            "#45B7D1"
        ));
        
        tips.add(new StudyTip(
            "🗓️ Create a Schedule",
            "Plan your study time in advance and stick to it. Schedule breaks and leisure time too.",
            "calendar",
            "#96CEB4"
        ));
        
        tips.add(new StudyTip(
            "🌟 Find Your Best Time",
            "Identify when you're most alert and focused during the day. Schedule difficult topics for these peak times.",
            "clock",
            "#FFEAA7"
        ));
        
        tips.add(new StudyTip(
            "🏃‍♂️ Stay Active",
            "Take regular breaks to stretch, walk, or exercise. Physical activity boosts brain function and memory.",
            "exercise",
            "#DDA0DD"
        ));
        
        tips.add(new StudyTip(
            "💧 Stay Hydrated",
            "Drink plenty of water during study sessions. Dehydration can affect concentration and memory.",
            "water",
            "#87CEEB"
        ));
        
        tips.add(new StudyTip(
            "🔍 Minimize Distractions",
            "Turn off notifications, use website blockers, and create a dedicated study environment.",
            "focus",
            "#FFB6C1"
        ));
        
        tips.add(new StudyTip(
            "😴 Get Enough Sleep",
            "Aim for 7-9 hours of sleep. Sleep is crucial for memory consolidation and learning.",
            "sleep",
            "#B19CD9"
        ));
        
        tips.add(new StudyTip(
            "📝 Take Smart Notes",
            "Use methods like Cornell notes, mind mapping, or summarizing. Review and revise your notes regularly.",
            "notes",
            "#F4A460"
        ));

        return tips;
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
