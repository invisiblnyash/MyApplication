package com.example.myapplication.model;



import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.*;

import com.example.myapplication.R;
import com.example.myapplication.model.Job;
import com.google.firebase.firestore.*;

public class JobDetailsActivity extends AppCompatActivity {

    private TextView tvTitle, tvDesc, tvPay, tvDate, tvLocation;
    private Button btnApply;
    private FirebaseFirestore db;
    private String jobId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_job_details);

        tvTitle = findViewById(R.id.tvTitle);
        tvDesc = findViewById(R.id.tvDesc);
        tvPay = findViewById(R.id.tvPay);
        tvDate = findViewById(R.id.tvDate);
        tvLocation = findViewById(R.id.tvLocation);
        btnApply = findViewById(R.id.btnApply);

        db = FirebaseFirestore.getInstance();
        jobId = getIntent().getStringExtra("jobId");

        loadJob();

        btnApply.setOnClickListener(v ->
                Toast.makeText(this, "In school project, you can just show 'Applied!'", Toast.LENGTH_SHORT).show());
    }

    private void loadJob() {
        db.collection("jobs").document(jobId).get()
                .addOnSuccessListener(doc -> {
                    Job job = doc.toObject(Job.class);
                    if (job != null) {
                        tvTitle.setText(job.getTitle());
                        tvDesc.setText(job.getDescription());
                        tvPay.setText(job.getPay() + " $");
                        tvDate.setText(job.getDate());
                        tvLocation.setText(job.getLocation());
                    }
                });
    }
}

