package com.example.votevellore;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Toast;
import com.example.votevellore.databinding.ActivityAddPartyBinding;

public class AddParty extends AppCompatActivity {
    private ActivityAddPartyBinding binding;
    private DBConnection db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddPartyBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        db = new DBConnection(this);

        binding.addpartyb.setOnClickListener(v -> callInsert());
    }

    public void callInsert() {
        String cn = binding.cname.getText().toString().trim();
        String pn = binding.pname.getText().toString().trim();
        
        if (!cn.isEmpty() && !pn.isEmpty()) {
            if (db.insertParty(pn, cn)) {
                Toast.makeText(this, "Party Added successfully!!", Toast.LENGTH_SHORT).show();
                binding.cname.setText("");
                binding.pname.setText("");
            } else {
                Toast.makeText(this, "Error adding party (maybe name already exists)!!", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "All fields are required!!", Toast.LENGTH_SHORT).show();
        }
    }
}