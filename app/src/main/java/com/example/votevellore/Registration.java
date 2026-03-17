package com.example.votevellore;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import com.example.votevellore.databinding.ActivityRegistrationBinding;

public class Registration extends AppCompatActivity {
    private ActivityRegistrationBinding binding;
    private DBConnection db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegistrationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        db = new DBConnection(this);
        
        binding.button.setOnClickListener(v -> insertUser());
    }

    public void insertUser() {
        String name = binding.name.getText().toString().trim();
        String a = binding.aadhar.getText().toString().trim();
        String v = binding.voter.getText().toString().trim();
        String p = binding.password.getText().toString().trim();
        String cp = binding.cpass.getText().toString().trim();
        
        if (!name.isEmpty() && !a.isEmpty() && !v.isEmpty() && !p.isEmpty() && !cp.isEmpty()) {
            if (p.equals(cp)) {
                if (!db.checkUserinDB(a, v)) {
                    boolean ifexistsInVoters = db.checkAVinDB(a, v);
                    if (ifexistsInVoters) {
                        boolean checkinsert = db.addUser(name, a, v, p);
                        if (checkinsert) {
                            Toast.makeText(this, "You have been successfully registered!!", Toast.LENGTH_LONG).show();
                            Intent intent = new Intent(this, Login.class);
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(this, "Error during registration. Please try again.", Toast.LENGTH_LONG).show();
                        }
                    } else {
                        Toast.makeText(this, "Sorry, your Aadhaar and Voter ID are not valid or do not match in our records!!", Toast.LENGTH_LONG).show();
                    }
                } else {
                    Toast.makeText(this, "You are already registered, please login!!", Toast.LENGTH_LONG).show();
                }
            } else {
                Toast.makeText(this, "Passwords do not match!!", Toast.LENGTH_LONG).show();
            }
        } else {
            Toast.makeText(this, "All fields are required!!", Toast.LENGTH_LONG).show();
        }
    }
}