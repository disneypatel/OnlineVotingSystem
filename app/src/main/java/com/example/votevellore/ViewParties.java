package com.example.votevellore;

import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import com.example.votevellore.databinding.ActivityViewPartiesBinding;
import java.util.ArrayList;

public class ViewParties extends AppCompatActivity {
    private ActivityViewPartiesBinding binding;
    private DBConnection controllerdb;
    private final ArrayList<String> Name = new ArrayList<>();
    private final ArrayList<String> CName = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityViewPartiesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        controllerdb = new DBConnection(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        displayData();
    }

    private void displayData() {
        Cursor cursor = controllerdb.getAllParties();

        Name.clear();
        CName.clear();

        if (cursor != null) {
            int nameIndex = cursor.getColumnIndex("name");
            int candidateIndex = cursor.getColumnIndex("candidate");
            
            if (cursor.moveToFirst()) {
                do {
                    if (nameIndex != -1) Name.add(cursor.getString(nameIndex));
                    if (candidateIndex != -1) CName.add(cursor.getString(candidateIndex));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
        
        CustomAdapter ca = new CustomAdapter(ViewParties.this, Name, CName);
        binding.lvParties.setAdapter(ca);
    }
}