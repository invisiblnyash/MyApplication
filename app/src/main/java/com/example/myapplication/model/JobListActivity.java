package com.example.myapplication.model;


import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;

import android.os.Bundle;
import android.widget.Toast;

import com.example.myapplication.R;
import com.example.myapplication.model.Job;
import com.google.firebase.firestore.*;

import java.util.ArrayList;
import java.util.List;

public class JobListActivity extends AppCompatActivity {

    private RecyclerView rvJobs;
    private JobAdapter adapter;
    private List<Job> jobList = new ArrayList<>();
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_job_list);

        rvJobs = findViewById(R.id.rvJobs);
        rvJobs.setLayoutManager(new LinearLayoutManager(this));

        adapter = new JobAdapter(this, jobList);
        rvJobs.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();
        loadJobs();
    }

    private void loadJobs() {
        db.collection("jobs")
                .whereEqualTo("status", "open")
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        Toast.makeText(this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                        return;
                    }

                    jobList.clear();
                    for (DocumentSnapshot doc : value.getDocuments()) {
                        Job job = doc.toObject(Job.class);
                        if (job != null) {
                            job.setId(doc.getId());
                            jobList.add(job);
                        }
                    }
                    adapter.notifyDataSetChanged();
                });
    }
}

