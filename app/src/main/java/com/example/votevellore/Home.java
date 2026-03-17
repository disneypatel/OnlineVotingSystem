package com.example.votevellore;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import com.example.votevellore.databinding.ActivityHomeBinding;

public class Home extends AppCompatActivity {
    private ActivityHomeBinding binding;
    private String vid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        vid = getIntent().getStringExtra("voterid");

        binding.button14.setOnClickListener(v -> {
            new AlertDialog.Builder(Home.this)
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

        binding.button9.setOnClickListener(v -> {
            Intent i = new Intent(getApplicationContext(), ViewProfile.class);
            i.putExtra("voterid", vid);
            startActivity(i);
        });

        binding.button7.setOnClickListener(v -> {
            Intent i = new Intent(getApplicationContext(), ViewParties.class);
            startActivity(i);
        });

        binding.button6.setOnClickListener(v -> {
            Intent i = new Intent(getApplicationContext(), VotingPage.class);
            i.putExtra("voterid", vid);
            startActivity(i);
        });

        binding.button8.setOnClickListener(v -> {
            Intent i = new Intent(getApplicationContext(), Results.class);
            i.putExtra("voterid", vid);
            startActivity(i);
        });
    }
}