package com.example.votevellore;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import com.example.votevellore.databinding.ActivityVotingPageBinding;
import java.util.ArrayList;

public class VotingPage extends AppCompatActivity {
    private ActivityVotingPageBinding binding;
    private final ArrayList<String> parties = new ArrayList<>();
    private DBConnection dbc;
    private String selectedParty = "";
    private String vid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityVotingPageBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        vid = getIntent().getStringExtra("voterid");
        dbc = new DBConnection(VotingPage.this);
        
        loadParties();
        setupRadioGroup();

        binding.button15.setOnClickListener(v -> callInsertVote());
    }

    private void loadParties() {
        parties.clear();
        SQLiteDatabase db = dbc.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT name FROM Parties", null);

        if (cursor != null) {
            int nameIndex = cursor.getColumnIndex("name");
            if (cursor.moveToFirst()) {
                do {
                    if (nameIndex != -1) parties.add(cursor.getString(nameIndex));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
    }

    private void setupRadioGroup() {
        binding.rgvote.removeAllViews();
        for (String party : parties) {
            RadioButton rb = new RadioButton(this);
            rb.setText(party);
            rb.setTextSize(20);
            rb.setPadding(10, 10, 10, 10);
            RadioGroup.LayoutParams params = new RadioGroup.LayoutParams(
                    RadioGroup.LayoutParams.MATCH_PARENT, 
                    RadioGroup.LayoutParams.WRAP_CONTENT
            );
            binding.rgvote.addView(rb, params);
        }

        binding.rgvote.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton rb = findViewById(checkedId);
            if (rb != null) {
                selectedParty = rb.getText().toString();
            }
        });
    }

    public void callInsertVote() {
        if (!selectedParty.isEmpty()) {
            if (binding.checkBox.isChecked()) {
                if (dbc.insertVote(vid, selectedParty)) {
                    Toast.makeText(this, "Thank you for voting!", Toast.LENGTH_SHORT).show();
                    finish(); // Go back after voting
                } else {
                    Toast.makeText(this, "Error: You might have already voted!", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Please confirm your choice by checking the box", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Please select a party!", Toast.LENGTH_SHORT).show();
        }
    }
}