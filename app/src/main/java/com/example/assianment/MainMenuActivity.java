package com.example.assianment;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainMenuActivity extends AppCompatActivity {
    MediaPlayer mediaPlayer;
    @Override
    protected void onCreate(Bundle savedInstanceState) { //show the main menu
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_menu);
        mediaPlayer = MediaPlayer.create(this, R.raw.home);
        mediaPlayer.start();
    }
    public void ClickClose(View view) { //move back to amin activity
        mediaPlayer.stop();
        Intent intent = new Intent(this, ExitActivity.class);
        startActivity(intent);
    }

    public void ClickRanking(View view){ //move to ranking page
        mediaPlayer.stop();
        Intent i = new Intent(this, RankingActivity.class);
        startActivity(i);
    }

    public void ClickRecord(View view){ //move to record page
        mediaPlayer.stop();
        Intent i = new Intent(this, RecordsActivity.class);
        startActivity(i);
    }

    public void ClickPlay(View view){ //play game
        mediaPlayer.stop();
        Intent i = new Intent(this, StageMenuActivity.class);
        startActivity(i);
    }
}