package com.example.votevellore;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import com.example.votevellore.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.button3.setOnClickListener(v -> openRegister());
        binding.button4.setOnClickListener(v -> openLogin());
        binding.button10.setOnClickListener(v -> openAdminLogin());
    }

    public void openRegister() {
        Intent intent = new Intent(this, Registration.class);
        startActivity(intent);
    }

    public void openLogin() {
        Intent intent = new Intent(this, Login.class);
        startActivity(intent);
    }

    public void openAdminLogin() {
        Intent intent = new Intent(this, AdminLogin.class);
        startActivity(intent);
    }
}