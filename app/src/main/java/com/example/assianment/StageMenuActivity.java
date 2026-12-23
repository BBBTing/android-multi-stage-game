package com.example.assianment;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class StageMenuActivity extends AppCompatActivity {
    MediaPlayer mediaPlayer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_stage_menu);
        mediaPlayer = MediaPlayer.create(this, R.raw.stagemenubgm);
        mediaPlayer.start();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void ClickGrowing(View view) {
        mediaPlayer.stop();
        Intent intent = new Intent(this, StageOneActivity.class);
        startActivity(intent);
    }

    public void ClickMighty(View view) {
        mediaPlayer.stop();
        Intent intent = new Intent(this, StageTwoActivity.class);
        startActivity(intent);
    }

    public void ClickDragon(View view) {
        mediaPlayer.stop();
        Intent intent = new Intent(this, StageThreeActivity.class);
        startActivity(intent);
    }

    public void ClickPeagasus(View view) {
        mediaPlayer.stop();
        Intent intent = new Intent(this, StageFourActivity.class);
        startActivity(intent);
    }

    public void ClickTitan(View view) {
        mediaPlayer.stop();
        Intent intent = new Intent(this, StageFiveActivity.class);
        startActivity(intent);
    }

    public void ClickUT(View view) {
        mediaPlayer.stop();
        Intent intent = new Intent(this, UtStageActivity.class);
        startActivity(intent);
    }

    public void ClickBack(View view) {
        mediaPlayer.stop();
        Intent intent = new Intent(this, MainMenuActivity.class);
        startActivity(intent);
    }
}