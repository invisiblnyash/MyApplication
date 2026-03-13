package com.example.myapplication; // Replace with your actual package name

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar; // Optional
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
// Optional: If you want to store additional user info in Firestore/Realtime DB
// import com.google.firebase.firestore.FirebaseFirestore;
// import java.util.HashMap;
// import java.util.Map;

public class SignUpActivity extends AppCompatActivity {

    private static final String TAG = "SignUpActivity";

    // UI elements
    private TextInputEditText editTextEmailSignUp;
    private TextInputEditText editTextPasswordSignUp;
    private TextInputEditText editTextConfirmPasswordSignUp;
    private Button buttonSignUpUser;
    private TextView textViewLoginLink;
    private ProgressBar progressBarSignUp; // Optional

    // Firebase Auth
    private FirebaseAuth mAuth;
    // Optional: Firebase Firestore
    // private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();
        // Optional: Initialize Firestore
        // db = FirebaseFirestore.getInstance();

        // Initialize UI elements
        editTextEmailSignUp = findViewById(R.id.editTextEmailSignUp);
        editTextPasswordSignUp = findViewById(R.id.editTextPasswordSignUp);
        editTextConfirmPasswordSignUp = findViewById(R.id.editTextConfirmPasswordSignUp);
        buttonSignUpUser = findViewById(R.id.buttonSignUpUser);
        textViewLoginLink = findViewById(R.id.textViewLoginLink);
        // progressBarSignUp = findViewById(R.id.progressBarSignUp); // Uncomment if you add a ProgressBar

        buttonSignUpUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerUser();
            }
        });

        textViewLoginLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate back to LoginActivity
                Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
                startActivity(intent);
                finish(); // Finish SignUpActivity so user can't go back to it with back button
            }
        });
    }

    private void registerUser() {
        String email = editTextEmailSignUp.getText().toString().trim();
        String password = editTextPasswordSignUp.getText().toString().trim();
        String confirmPassword = editTextConfirmPasswordSignUp.getText().toString().trim();

        // --- Validations ---
        if (TextUtils.isEmpty(email)) {
            editTextEmailSignUp.setError("Email is required.");
            editTextEmailSignUp.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editTextEmailSignUp.setError("Please enter a valid email address.");
            editTextEmailSignUp.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            editTextPasswordSignUp.setError("Password is required.");
            editTextPasswordSignUp.requestFocus();
            return;
        }

        if (password.length() < 6) {
            editTextPasswordSignUp.setError("Password must be at least 6 characters long.");
            editTextPasswordSignUp.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(confirmPassword)) {
            editTextConfirmPasswordSignUp.setError("Confirm password is required.");
            editTextConfirmPasswordSignUp.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            editTextConfirmPasswordSignUp.setError("Passwords do not match.");
            editTextConfirmPasswordSignUp.requestFocus();
            // Clear the confirm password field or both password fields for better UX
            editTextPasswordSignUp.setText("");
            editTextConfirmPasswordSignUp.setText("");
            return;
        }
        // --- End Validations ---

        // Optional: Show ProgressBar
        if (progressBarSignUp != null) {
            progressBarSignUp.setVisibility(View.VISIBLE);
        }
        buttonSignUpUser.setEnabled(false);

        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        // Optional: Hide ProgressBar
                        if (progressBarSignUp != null) {
                            progressBarSignUp.setVisibility(View.GONE);
                        }
                        buttonSignUpUser.setEnabled(true);

                        if (task.isSuccessful()) {
                            // Sign in success
                            Log.d(TAG, "createUserWithEmail:success");
                            FirebaseUser user = mAuth.getCurrentUser();
                            Toast.makeText(SignUpActivity.this, "Registration successful. Welcome " + (user != null ? user.getEmail() : ""), Toast.LENGTH_LONG).show();

                            // Optional: Send verification email
                            if (user != null) {
                                user.sendEmailVerification()
                                        .addOnCompleteListener(new OnCompleteListener<Void>() {
                                            @Override
                                            public void onComplete(@NonNull Task<Void> task) {
                                                if (task.isSuccessful()) {
                                                    Log.d(TAG, "Verification email sent.");
                                                    Toast.makeText(SignUpActivity.this,
                                                            "Verification email sent to " + user.getEmail(),
                                                            Toast.LENGTH_SHORT).show();
                                                } else {
                                                    Log.e(TAG, "sendEmailVerification", task.getException());
                                                    Toast.makeText(SignUpActivity.this,
                                                            "Failed to send verification email.",
                                                            Toast.LENGTH_SHORT).show();
                                                }
                                            }
                                        });
                            }

                            // Optional: Store additional user data in Firestore or Realtime Database
                            // saveAdditionalUserData(user, "User's Full Name", "user_nickname");


                            // Navigate to Login screen (or main app screen if auto-login after signup)
                            Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
                            // Add flags to clear the back stack and make LoginActivity the new root
                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                            finish(); // Finish SignUpActivity

                        } else {
                            // If sign in fails, display a message to the user.
                            Log.w(TAG, "createUserWithEmail:failure", task.getException());
                            Toast.makeText(SignUpActivity.this, "Authentication failed: " +
                                            (task.getException() != null ? task.getException().getMessage() : "Unknown error"),
                                    Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }

    // Optional: Method to save additional user data to Firestore
    /*
    private void saveAdditionalUserData(FirebaseUser firebaseUser, String fullName, String nickname) {
        if (firebaseUser != null && db != null) {
            Map<String, Object> user = new HashMap<>();
            user.put("uid", firebaseUser.getUid());
            user.put("email", firebaseUser.getEmail());
            user.put("fullName", fullName); // Example additional field
            user.put("nickname", nickname); // Example additional field
            user.put("createdAt", com.google.firebase.firestore.FieldValue.serverTimestamp()); // Timestamp

            db.collection("users").document(firebaseUser.getUid())
                .set(user)
                .addOnSuccessListener(aVoid -> Log.d(TAG, "User profile created for " + firebaseUser.getUid()))
                .addOnFailureListener(e -> Log.w(TAG, "Error adding user profile", e));
        }
    }
    */

    @Override
    protected void onStart() {
        super.onStart();
        // If a user is already logged in (e.g., from a previous session),
        // you might want to redirect them away from the sign-up screen.
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            // Example: Navigate to MainActivity if user is already logged in
            // Intent intent = new Intent(SignUpActivity.this, MainActivity.class);
            // startActivity(intent);
            // finish();
            Log.d(TAG, "User " + currentUser.getEmail() + " already signed in. Consider redirecting.");
        }
    }
}
