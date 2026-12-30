package com.noam.schooltrips.ui;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.google.android.material.textfield.TextInputEditText;
import com.noam.schooltrips.R;

// מסך התחברות / הרשמה
public class AuthActivity extends AppCompatActivity {

    private TextInputEditText etFirstName;
    private TextInputEditText etLastName;
    private TextInputEditText etEmail;
    private TextInputEditText etPassword;
    private RadioGroup rgRole;
    private MaterialRadioButton rbStudent;
    private MaterialRadioButton rbTeacher;
    private LinearLayout layoutStudent;
    private Spinner spinnerGrade;
    private MaterialSwitch switchAllergies;
    private TextInputEditText etAllergyDetails;
    private LinearLayout layoutTeacher;
    private TextInputEditText etTeacherPasscode;
    private MaterialButton btnRegister;
    private MaterialButton btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);
        initViews();
    }

    private void initViews() {
        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        rgRole = findViewById(R.id.rgRole);
        rbStudent = findViewById(R.id.rbStudent);
        rbTeacher = findViewById(R.id.rbTeacher);
        layoutStudent = findViewById(R.id.layoutStudent);
        spinnerGrade = findViewById(R.id.spinnerGrade);
        switchAllergies = findViewById(R.id.switchAllergies);
        etAllergyDetails = findViewById(R.id.etAllergyDetails);
        layoutTeacher = findViewById(R.id.layoutTeacher);
        etTeacherPasscode = findViewById(R.id.etTeacherPasscode);
        btnRegister = findViewById(R.id.btnRegister);
        btnLogin = findViewById(R.id.btnLogin);
    }
}
