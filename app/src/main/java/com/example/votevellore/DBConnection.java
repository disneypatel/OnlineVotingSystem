package com.example.votevellore;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBConnection extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "Voters.db";
    private static final int DATABASE_VERSION = 1;

    public DBConnection(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE Voters(_id INTEGER PRIMARY KEY AUTOINCREMENT, aadhar TEXT UNIQUE NOT NULL, voterid TEXT UNIQUE NOT NULL)");
        db.execSQL("CREATE TABLE Users(_id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, aadharid TEXT UNIQUE NOT NULL, voterid TEXT UNIQUE NOT NULL, password TEXT NOT NULL)");
        db.execSQL("CREATE TABLE Parties(_id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL UNIQUE, candidate TEXT NOT NULL)");
        db.execSQL("CREATE TABLE Votes(_id INTEGER PRIMARY KEY AUTOINCREMENT, voterid TEXT NOT NULL UNIQUE, partyname TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Voters");
        db.execSQL("DROP TABLE IF EXISTS Users");
        db.execSQL("DROP TABLE IF EXISTS Parties");
        db.execSQL("DROP TABLE IF EXISTS Votes");
        onCreate(db);
    }

    public Boolean insertVoter(String aadhar, String voterid) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("aadhar", aadhar);
        contentValues.put("voterid", voterid);
        long result = db.insert("Voters", null, contentValues);
        return result != -1;
    }

    public Boolean insertVote(String voterid, String pname) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("voterid", voterid);
        contentValues.put("partyname", pname);
        long result = db.insert("Votes", null, contentValues);
        return result != -1;
    }

    public Boolean insertParty(String name, String cname) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", name);
        contentValues.put("candidate", cname);
        long result = db.insert("Parties", null, contentValues);
        return result != -1;
    }

    public boolean checkVoterinDB(String aadhar, String voter) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor mcursor = db.rawQuery("SELECT * FROM Voters WHERE aadhar =? OR voterid =?", new String[]{aadhar, voter});
        boolean exists = (mcursor != null && mcursor.getCount() > 0);
        if (mcursor != null) mcursor.close();
        return exists;
    }

    public Boolean addUser(String name, String aadhar, String voterid, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", name);
        contentValues.put("aadharid", aadhar);
        contentValues.put("voterid", voterid);
        contentValues.put("password", password);
        long result = db.insert("Users", null, contentValues);
        return result != -1;
    }

    public boolean checkAVinDB(String aadhar, String voter) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor mcursor = db.rawQuery("SELECT * FROM Voters WHERE aadhar =? AND voterid =?", new String[]{aadhar, voter});
        boolean exists = (mcursor != null && mcursor.getCount() > 0);
        if (mcursor != null) mcursor.close();
        return exists;
    }

    public boolean checkUserinDB(String aadhar, String voter) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor mcursor = db.rawQuery("SELECT * FROM Users WHERE aadharid =? OR voterid =?", new String[]{aadhar, voter});
        boolean exists = (mcursor != null && mcursor.getCount() > 0);
        if (mcursor != null) mcursor.close();
        return exists;
    }

    public boolean LoginCheck(String voter, String psw) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor mcursor = db.rawQuery("SELECT * FROM Users WHERE voterid =? AND password =?", new String[]{voter, psw});
        boolean exists = (mcursor != null && mcursor.getCount() > 0);
        if (mcursor != null) mcursor.close();
        return exists;
    }

    public Cursor getUserprofile(String voterid) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM Users WHERE voterid =?", new String[]{voterid});
    }

    public Boolean updatePassword(String voterid, String pass) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("password", pass);
        long result = db.update("Users", cv, "voterid=?", new String[]{voterid});
        return result != -1;
    }

    public Cursor getUserVoted(String voterid) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT partyname FROM Votes WHERE voterid =?", new String[]{voterid});
    }

    public Cursor getLeading() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT partyname FROM Votes GROUP BY partyname ORDER BY COUNT(partyname) DESC LIMIT 1", null);
    }
    
    public Cursor getAllParties() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM Parties", null);
    }

    public Cursor getVoteCounts() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT partyname, COUNT(partyname) as vote_count FROM Votes GROUP BY partyname ORDER BY vote_count DESC", null);
    }
}