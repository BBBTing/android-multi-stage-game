package com.example.assianment;

import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageButton;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    VideoView backgroundVideo;
    ImageButton imageButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) { //show the main image and video
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        backgroundVideo = findViewById(R.id.background_video);
        backgroundVideo.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.main));
        backgroundVideo.start();
        imageButton = findViewById(R.id.image_button);
        DBHelper db = new DBHelper();
        db.create();
        ObjectAnimator animator = (ObjectAnimator) AnimatorInflater.loadAnimator(this, R.animator.alpha_animation);
        animator.setTarget(imageButton);
        animator.start();
    }

    public void ClickStart(View view) { //move to main menu
        final MediaPlayer mediaPlayer = MediaPlayer.create(this, R.raw.start);
        mediaPlayer.start();
        imageButton.animate()
                .scaleX(1.2f)
                .scaleY(1.2f)
                .setDuration(500)
                .setInterpolator(new DecelerateInterpolator())
                .withEndAction(() -> {
                    backgroundVideo.pause();
                    // 跳轉到第二頁的邏輯
                    Intent intent = new Intent(this, MainMenuActivity.class);
                    startActivity(intent);
                })
                .start();
    }
}