package com.noam.schooltrips.ui;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.noam.schooltrips.R;

// פיד הטיולים
public class FeedFragment extends Fragment {

    private RecyclerView rvTrips;
    private FloatingActionButton fabCreateTrip;

    public FeedFragment() {
        super(R.layout.fragment_feed);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
    }

    private void initViews(View view) {
        rvTrips = view.findViewById(R.id.rvTrips);
        fabCreateTrip = view.findViewById(R.id.fabCreateTrip);
    }
}
