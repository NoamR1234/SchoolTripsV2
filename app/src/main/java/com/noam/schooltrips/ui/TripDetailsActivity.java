package com.noam.schooltrips.ui;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.noam.schooltrips.R;

// פרטי טיול ואישור הגעה
public class TripDetailsActivity extends AppCompatActivity {

    private MaterialToolbar toolbar;
    private ImageView ivTripImage;
    private TextView tvTitle;
    private TextView tvLocation;
    private TextView tvDateTime;
    private TextView tvDescription;
    private TextView tvEquipment;
    private TextView tvChaperones;
    private FrameLayout mapContainer;
    private MaterialButton btnAttending;
    private MaterialButton btnNotAttending;
    private TextView tvLockMessage;
    private MaterialButton btnDashboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);
        initViews();
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        ivTripImage = findViewById(R.id.ivTripImage);
        tvTitle = findViewById(R.id.tvTitle);
        tvLocation = findViewById(R.id.tvLocation);
        tvDateTime = findViewById(R.id.tvDateTime);
        tvDescription = findViewById(R.id.tvDescription);
        tvEquipment = findViewById(R.id.tvEquipment);
        tvChaperones = findViewById(R.id.tvChaperones);
        mapContainer = findViewById(R.id.mapContainer);
        btnAttending = findViewById(R.id.btnAttending);
        btnNotAttending = findViewById(R.id.btnNotAttending);
        tvLockMessage = findViewById(R.id.tvLockMessage);
        btnDashboard = findViewById(R.id.btnDashboard);
    }
}
