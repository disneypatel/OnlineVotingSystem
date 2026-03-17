package com.example.votevellore;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

public class Results extends AppCompatActivity {
    TextView t1, t2;
    DBConnection db;
    String vid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);
        
        t1 = findViewById(R.id.textView15);
        t2 = findViewById(R.id.textView17);
        
        Intent iin = getIntent();
        Bundle b = iin.getExtras();
        if (b != null) {
            vid = (String) b.get("voterid");
        }
        
        db = new DBConnection(Results.this);
        
        // My Vote
        Cursor cursor = db.getUserVoted(vid);
        if (cursor != null && cursor.moveToFirst()) {
            String name = cursor.getString(0);
            t1.setText(name);
            cursor.close();
        } else {
            t1.setText("Not Voted");
        }
        
        // Leading Party
        Cursor pcursor = db.getLeading();
        if (pcursor != null && pcursor.moveToFirst()) {
            String name = pcursor.getString(0);
            t2.setText(name);
            pcursor.close();
        } else {
            t2.setText("No Votes Yet");
        }
    }
}