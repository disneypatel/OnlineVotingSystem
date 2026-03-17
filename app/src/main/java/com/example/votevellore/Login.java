package com.example.votevellore;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import com.example.votevellore.databinding.ActivityLoginBinding;

public class Login extends AppCompatActivity {
    private ActivityLoginBinding binding;
    private DBConnection db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        db = new DBConnection(this);
        
        binding.button2.setOnClickListener(v -> openHome());
    }

    public void openHome() {
        String v = binding.aaadhar.getText().toString().trim();
        String p = binding.avoter.getText().toString().trim();
        
        if (!v.isEmpty() && !p.isEmpty()) {
            if (db.LoginCheck(v, p)) {
                Toast.makeText(this, "Logging in!!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, Home.class);
                intent.putExtra("voterid", v);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Not registered or Invalid details!!", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "All fields are required!!", Toast.LENGTH_SHORT).show();
        }
    }
}