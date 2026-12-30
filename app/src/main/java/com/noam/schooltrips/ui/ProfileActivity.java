package com.noam.schooltrips.ui;

import android.os.Bundle;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;
import com.noam.schooltrips.R;

// פרופיל אישי ורפואי של התלמיד
public class ProfileActivity extends AppCompatActivity {

    private MaterialToolbar toolbar;
    private TextView tvFullName;
    private TextView tvEmail;
    private Spinner spinnerGrade;
    private MaterialSwitch switchAllergies;
    private TextInputEditText etAllergyDetails;
    private MaterialButton btnSave;
    private MaterialButton btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        initViews();
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        tvFullName = findViewById(R.id.tvFullName);
        tvEmail = findViewById(R.id.tvEmail);
        spinnerGrade = findViewById(R.id.spinnerGrade);
        switchAllergies = findViewById(R.id.switchAllergies);
        etAllergyDetails = findViewById(R.id.etAllergyDetails);
        btnSave = findViewById(R.id.btnSave);
        btnLogout = findViewById(R.id.btnLogout);
    }
}
