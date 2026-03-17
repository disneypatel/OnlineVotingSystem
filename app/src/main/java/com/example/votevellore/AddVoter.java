package com.example.votevellore;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Toast;
import com.example.votevellore.databinding.ActivityAddVoterBinding;

public class AddVoter extends AppCompatActivity {
    private ActivityAddVoterBinding binding;
    private DBConnection db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddVoterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        db = new DBConnection(this);

        binding.button2.setOnClickListener(v -> callInsert());
    }

    private boolean isNumeric(String str) {
        if (str == null) return false;
        return str.matches("\\d+");
    }

    public void callInsert() {
        String aadharTXT = binding.aaadhar.getText().toString().trim();
        String voterTXT = binding.avoter.getText().toString().trim();

        if (aadharTXT.isEmpty() || voterTXT.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isNumeric(aadharTXT) || aadharTXT.length() != 12) {
            Toast.makeText(this, "Aadhaar must be exactly 12 digits", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isNumeric(voterTXT) || voterTXT.length() != 7) {
            Toast.makeText(this, "Voter ID must be exactly 7 digits", Toast.LENGTH_SHORT).show();
            return;
        }

        if (db.checkVoterinDB(aadharTXT, voterTXT)) {
            Toast.makeText(this, "Voter already exists in database!!", Toast.LENGTH_SHORT).show();
        } else {
            if (db.insertVoter(aadharTXT, voterTXT)) {
                Toast.makeText(this, "Voter Added successfully!!", Toast.LENGTH_SHORT).show();
                binding.aaadhar.setText("");
                binding.avoter.setText("");
            } else {
                Toast.makeText(this, "Error adding voter!!", Toast.LENGTH_SHORT).show();
            }
        }
    }
}