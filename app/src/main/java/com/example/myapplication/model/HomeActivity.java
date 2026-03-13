package com.example.myapplication.model;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.example.myapplication.R;

public class HomeActivity extends AppCompatActivity {

    private Button btnFindJobs, btnPostJob, btnMyJobs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnFindJobs = findViewById(R.id.btnFindJobs);
        btnPostJob = findViewById(R.id.btnPostJob);
        btnMyJobs = findViewById(R.id.btnMyJobs);

        btnFindJobs.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, JobListActivity.class)));

        btnPostJob.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, CreateJobActivity.class)));

        btnMyJobs.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, MyJobsActivity.class)));
    }
}

