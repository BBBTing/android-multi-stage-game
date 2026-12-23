package com.example.assianment;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import java.time.LocalDate;
import java.time.LocalTime;

public class DBHelper {
    SQLiteDatabase db;
    String sql;


    public void create() { //create a database
        try {
            db = SQLiteDatabase.openDatabase("/data/data/com.example.assianment/GamesDB", null, SQLiteDatabase.CREATE_IF_NECESSARY);
            sql = "CREATE TABLE IF NOT EXISTS GamesLog  (gameID int,playDate text, playTime text, duration text,correctCount int ,  PRIMARY KEY (gameID, playTime));";
            db.close();
        } catch (SQLException exception) {

        }
    }
    public int insert(long playTime, int correctCount) { //insert data to database
        int gameId = 001;
        FormatHelper fhp = new FormatHelper();
        LocalDate today = LocalDate.now();
        String formattedDate = fhp.formatPlayDate(today);
        LocalTime current = LocalTime.now();
        String TodayTimeStr = fhp.formatPlayTime(current);
        String playTimeStr = fhp.formatGameTime(playTime);
        try {
            db = SQLiteDatabase.openDatabase("/data/data/com.example.assianment/GamesDB", null, SQLiteDatabase.OPEN_READWRITE);
            ContentValues contentValues = new ContentValues();
            contentValues.put("playDate",gameId);
            contentValues.put("playDate",formattedDate);
            contentValues.put("playTime", TodayTimeStr);
            contentValues.put("duration", playTimeStr);
            contentValues.put("correctCount", correctCount);
            int result = (int)db.insert("GamesLog",null,contentValues);
            db.close();
            return result;
        } catch (SQLException exception) {
            return 0;
        }
    }

    public String query(){ //query data form db
        Cursor cursor = null;
        String dataStr = "";
        String dataStrHeader = String.format("%8s %-10s %-12s %-10s %10s\n","GameID","PlayDate","PlayTime","Duration","CorrectCount");
        dataStr+=dataStrHeader;
        try{
            db = SQLiteDatabase.openDatabase("/data/data/com.example.assianment/GamesDB",null,SQLiteDatabase.OPEN_READONLY);
            cursor = db.rawQuery("SELECT * FROM GamesLog",null);
            while (cursor.moveToNext()){
                int gameIDIndex = cursor.getColumnIndex("gameID");
                int playDateIndex = cursor.getColumnIndex("playDate");
                int playTimeIndex = cursor.getColumnIndex("playTime");
                int durationIndex = cursor.getColumnIndex("duration");
                int correctCountIndex = cursor.getColumnIndex("correctCount");

                if(gameIDIndex >= 0 && playDateIndex >= 0 && playTimeIndex >= 0 && durationIndex >= 0 && correctCountIndex >= 0){
                    int gameID = cursor.getInt(gameIDIndex);
                    String playDate = cursor.getString(playDateIndex);
                    String playTime = cursor.getString(playTimeIndex);
                    String duration = cursor.getString(durationIndex);
                    int correctCount = cursor.getInt(correctCountIndex);

                    dataStr += String.format("%4d %-18s %-16s %-12s %4d\n",gameID,playDate,playTime,duration,correctCount);
                }
            }
            db.close();
            return dataStr;
        }catch (SQLException e){
            return dataStr;
        }
    }
}
