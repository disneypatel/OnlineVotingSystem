package com.example.votevellore;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Toast;
import com.example.votevellore.databinding.ActivityViewProfileBinding;

public class ViewProfile extends AppCompatActivity {
    private ActivityViewProfileBinding binding;
    private String vid;
    private DBConnection db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityViewProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        vid = getIntent().getStringExtra("voterid");
        db = new DBConnection(this);

        loadProfile();

        binding.button2.setOnClickListener(v -> updatePass());
    }

    private void loadProfile() {
        Cursor cursor = db.getUserprofile(vid);
        if (cursor != null && cursor.moveToFirst()) {
            String name = cursor.getString(1);
            String aid = cursor.getString(2);
            binding.textView6.setText("Name: " + name);
            binding.textView7.setText("Aadhar ID: " + aid);
            binding.textView8.setText("Voter ID: " + vid);
            cursor.close();
        } else {
            Toast.makeText(this, "Profile not found!", Toast.LENGTH_SHORT).show();
            if (cursor != null) cursor.close();
        }
    }

    public void updatePass() {
        String p = binding.npass.getText().toString().trim();
        String cp = binding.cpass.getText().toString().trim();

        if (!p.isEmpty() && !cp.isEmpty()) {
            if (p.equals(cp)) {
                if (db.updatePassword(vid, p)) {
                    Toast.makeText(this, "Password updated successfully!!", Toast.LENGTH_SHORT).show();
                    binding.npass.setText("");
                    binding.cpass.setText("");
                } else {
                    Toast.makeText(this, "Error updating password!!", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Passwords must match!!", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "All fields are required!!", Toast.LENGTH_SHORT).show();
        }
    }
}