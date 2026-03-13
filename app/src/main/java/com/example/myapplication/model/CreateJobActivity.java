package com.example.myapplication.model;



import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.*;

import com.example.myapplication.R;
import com.example.myapplication.model.Job;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class CreateJobActivity extends AppCompatActivity {

    private EditText etJobTitle, etJobDescription, etJobPay, etJobDate, etJobLocation;
    private Button btnSaveJob;
    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_job);

        etJobTitle = findViewById(R.id.etJobTitle);
        etJobDescription = findViewById(R.id.etJobDescription);
        etJobPay = findViewById(R.id.etJobPay);
        etJobDate = findViewById(R.id.etJobDate);
        etJobLocation = findViewById(R.id.etJobLocation);
        btnSaveJob = findViewById(R.id.btnSaveJob);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        btnSaveJob.setOnClickListener(v -> saveJob());
    }

    private void saveJob() {
        String title = etJobTitle.getText().toString().trim();
        String desc = etJobDescription.getText().toString().trim();
        String payStr = etJobPay.getText().toString().trim();
        String date = etJobDate.getText().toString().trim();
        String location = etJobLocation.getText().toString().trim();

        if (title.isEmpty() || desc.isEmpty() || payStr.isEmpty() ||
                date.isEmpty() || location.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double pay = Double.parseDouble(payStr);
        String userId = mAuth.getCurrentUser().getUid();

        Job job = new Job(null, title, desc, pay, date, location, userId, "open");

        db.collection("jobs").add(job)
                .addOnSuccessListener(docRef -> {
                    Toast.makeText(this, "Job posted!", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}
