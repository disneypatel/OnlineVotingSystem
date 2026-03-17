package com.example.votevellore;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ListView;

import java.util.ArrayList;

public class ResultsAdmin extends AppCompatActivity {
    DBConnection controllerdb = new DBConnection(this);
    SQLiteDatabase db;
    private final ArrayList<String> Name = new ArrayList<>();
    private final ArrayList<String> Count = new ArrayList<>();
    ListView lv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results_admin);
        lv = findViewById(R.id.lvresults);
    }

    @Override
    protected void onResume() {
        super.onResume();
        displayData();
    }

    private void displayData() {
        db = controllerdb.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT partyname, count(partyname) as vote_count FROM Votes GROUP BY partyname ORDER BY vote_count DESC", null);

        Name.clear();
        Count.clear();

        if (cursor != null) {
            int partyNameIndex = cursor.getColumnIndex("partyname");
            int countIndex = cursor.getColumnIndex("vote_count");
            
            if (cursor.moveToFirst()) {
                do {
                    if (partyNameIndex != -1) Name.add(cursor.getString(partyNameIndex));
                    if (countIndex != -1) Count.add(cursor.getString(countIndex));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
        
        CustomAdapterResults ca = new CustomAdapterResults(ResultsAdmin.this, Name, Count);
        lv.setAdapter(ca);
    }
}