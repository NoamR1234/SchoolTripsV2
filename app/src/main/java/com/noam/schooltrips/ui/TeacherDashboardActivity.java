package com.noam.schooltrips.ui;

import android.os.Bundle;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.tabs.TabLayout;
import com.noam.schooltrips.R;

// דאשבורד מורה
public class TeacherDashboardActivity extends AppCompatActivity {

    private MaterialToolbar toolbar;
    private TextView tvAnsweredCount;
    private TextView tvPendingCount;
    private TextView tvAttendingCount;
    private TextView tvNotAttendingCount;
    private Spinner spinnerGradeFilter;
    private TabLayout tabLayout;
    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_dashboard);
        initViews();
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        tvAnsweredCount = findViewById(R.id.tvAnsweredCount);
        tvPendingCount = findViewById(R.id.tvPendingCount);
        tvAttendingCount = findViewById(R.id.tvAttendingCount);
        tvNotAttendingCount = findViewById(R.id.tvNotAttendingCount);
        spinnerGradeFilter = findViewById(R.id.spinnerGradeFilter);
        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
    }
}
