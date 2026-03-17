package com.example.votevellore;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import com.example.votevellore.databinding.ActivityAdminHomeBinding;

public class AdminHome extends AppCompatActivity {
    private ActivityAdminHomeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAdminHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.button5.setOnClickListener(v -> openAddVoter());

        binding.button11.setOnClickListener(v -> {
            Intent intent = new Intent(AdminHome.this, ResultsAdmin.class);
            startActivity(intent);
        });

        binding.button12.setOnClickListener(v -> {
            Intent intent = new Intent(AdminHome.this, AddParty.class);
            startActivity(intent);
        });

        binding.button13.setOnClickListener(v -> {
            new AlertDialog.Builder(AdminHome.this)
                    .setTitle("Logout")
                    .setMessage("Are you sure you want to logout?")
                    .setPositiveButton("Yes", (dialog, id) -> {
                        Intent i = new Intent(getApplicationContext(), MainActivity.class);
                        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(i);
                        finish();
                    })
                    .setNegativeButton("No", (dialog, id) -> dialog.cancel())
                    .show();
        });
    }

    public void openAddVoter() {
        Intent intent = new Intent(this, AddVoter.class);
        startActivity(intent);
    }
}