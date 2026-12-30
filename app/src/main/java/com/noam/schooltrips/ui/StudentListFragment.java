package com.noam.schooltrips.ui;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.noam.schooltrips.R;

// רשימת תלמידים - משמש את כל הלשוניות בדאשבורד
public class StudentListFragment extends Fragment {

    private RecyclerView rvStudents;

    public StudentListFragment() {
        super(R.layout.fragment_student_list);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
    }

    private void initViews(View view) {
        rvStudents = view.findViewById(R.id.rvStudents);
    }
}
