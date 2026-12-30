package com.noam.schooltrips.ui;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.noam.schooltrips.R;

// יצירת טיול חדש - מורים בלבד
public class CreateTripActivity extends AppCompatActivity {

    private MaterialToolbar toolbar;
    private ImageView ivTripImage;
    private MaterialButton btnCamera;
    private MaterialButton btnGallery;
    private TextInputEditText etTitle;
    private TextInputEditText etDescription;
    private TextInputEditText etLocation;
    private MaterialButton btnPickLocation;
    private MaterialButton btnPickDate;
    private MaterialButton btnDepartureTime;
    private MaterialButton btnReturnTime;
    private TextInputEditText etEquipment;
    private TextInputEditText etChaperones;
    private MaterialButton btnPublish;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_trip);
        initViews();
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        ivTripImage = findViewById(R.id.ivTripImage);
        btnCamera = findViewById(R.id.btnCamera);
        btnGallery = findViewById(R.id.btnGallery);
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        etLocation = findViewById(R.id.etLocation);
        btnPickLocation = findViewById(R.id.btnPickLocation);
        btnPickDate = findViewById(R.id.btnPickDate);
        btnDepartureTime = findViewById(R.id.btnDepartureTime);
        btnReturnTime = findViewById(R.id.btnReturnTime);
        etEquipment = findViewById(R.id.etEquipment);
        etChaperones = findViewById(R.id.etChaperones);
        btnPublish = findViewById(R.id.btnPublish);
    }
}
