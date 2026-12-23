package com.example.assianment;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Vibrator;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class StageFourActivity extends AppCompatActivity {
    QuestionHelper qhp = new QuestionHelper();
    DBHelper dbh = new DBHelper();

    boolean cansee = false;
    long endTime;
    long startTime;

    long playTime;

    private ProgressBar enemyHealthText, playerHealthText;

    private TextView tvTimeSet;
    private TextView numberText;
    private ImageView enemyImage;
    private ObjectAnimator enemyAnimator;
    private Vibrator vibrator;
    private MediaPlayer backgroundMusic, sfxCorrect, sfxWrong;

    private VideoView backgroundVideo,startVideo;

    private int enemyHealth, playerHealth;
    private int num1, num2;
    private Button[] options;
    private int correctAnswer;
    private Random random = new Random();

    private  int count;
    private CountDownTimer countDownTimer;
    @Override
    protected void onCreate(Bundle savedInstanceState) { //show ui after play the starting video, and start the game
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_stage_four);
        enemyHealthText = findViewById(R.id.enemy_health_bar);
        playerHealthText = findViewById(R.id.player_health_bar);
        numberText = findViewById(R.id.tvQuestion);
        enemyImage = findViewById(R.id.enemy_image);
        backgroundVideo = findViewById(R.id.background_video);
        backgroundVideo.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.stagethreebg));
        startVideo = findViewById(R.id.stagestart);
        startVideo.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.stagefourstart));
        enemyHealth = playerHealth = 10;
        count = 0;
        vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        backgroundMusic = MediaPlayer.create(this, R.raw.stageonebgm);
        sfxCorrect = MediaPlayer.create(this, R.raw.wrong);
        sfxWrong = MediaPlayer.create(this, R.raw.wrong);
        tvTimeSet = findViewById(R.id.tvTimeSet);
        options = new Button[]{
                findViewById(R.id.image_button1),
                findViewById(R.id.image_button2),
                findViewById(R.id.image_button3),
                findViewById(R.id.image_button4)
        };
        for (int i = 0; i < options.length; i++) {
            options[i].setVisibility(View.GONE);
        }
        startVideo.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mp) {
                startVideo.setVisibility(View.GONE);
                backgroundVideo.start();
                backgroundMusic.setLooping(true);
                backgroundMusic.start();
                for (int i = 0; i < options.length; i++) {
                    options[i].setVisibility(View.VISIBLE);
                }

                // 開始遊戲
                generateNewQuestion();
                countDownTimer.start();
                startTime = System.currentTimeMillis();
            }
        });
        startVideo.start();

        countDownTimer = new CountDownTimer(8000, 1000) {
            public void onTick(long millisUntilFinished) {
                int seconds = (int) (millisUntilFinished / 1000) % 60;
                int minutes = (int) (millisUntilFinished / (1000 * 60)) % 60;

                // Format the time string
                @SuppressLint("DefaultLocale") String formattedTime = String.format("%02d:%02d", minutes, seconds);

                // Update the TextView with the remaining time
                tvTimeSet.setText("Time :" + formattedTime + " sep");
            }

            public void onFinish() {
                if(playerHealth > 0 && enemyHealth >0 &&playerHealth != 6){
                    playerHealth--;
                    updateHealthUI();
                    generateNewQuestion();
                    countDownTimer.start();
                }
            }
        };
        for (Button button : options) {
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    checkAnswer(v);
                }
            });
        }
    }


    private void checkAnswer(View v) {//checking is answer turn and change health
        Button clickedButton = (Button) v;
        int selectedAnswer = -1;
        for (int i = 0; i < options.length; i++) {
            if (options[i] == clickedButton) {
                selectedAnswer = i;
                break;
            }
        }

        if (selectedAnswer == correctAnswer) {
            enemyHealth--;
            count++;
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
            sfxCorrect.start();
        } else {
            playerHealth--;
            count--;
            sfxWrong.start();
            Toast.makeText(this, "Incorrect. Answer is: "+ correctAnswer, Toast.LENGTH_SHORT).show();
            if(playerHealth == 6){
                for (int i = 0; i < options.length; i++) {
                    options[i].setVisibility(View.GONE);
                }
                backgroundMusic.stop();
                backgroundMusic = MediaPlayer.create(this, R.raw.senshi);
                countDownTimer.cancel();
                startVideo.setVisibility(View.VISIBLE);
                startVideo.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.stargefourpdup));
                startVideo.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    @Override
                    public void onCompletion(MediaPlayer mp) {
                        startVideo.setVisibility(View.GONE);
                        cansee = true;
                        countDownTimer.start();
                        updateHealthUI();
                        generateNewQuestion();
                        backgroundMusic.start();
                        for (int i = 0; i < options.length; i++) {
                            options[i].setVisibility(View.VISIBLE);
                        }
                    }
                });
                startVideo.start();
            }
        }
        updateHealthUI();
        generateNewQuestion();
        countDownTimer.start();
    }

    private void generateNewQuestion() {//make a new question
        // 生成隨機數字計算題
        num1 = qhp.getRandomNumber(1, 40);
        num2 = qhp.getRandomNumber(1, 40);
        int operation = qhp.getRandomNumber(0, 3);
        int correctAnswer = 0;
        this.correctAnswer = random.nextInt(4);
        switch (operation) {
            case 0:
                correctAnswer = num1 + num2;
                numberText.setText(num1 + " + " + num2);
                break;
            case 1:
                if(num1 < num2){
                    correctAnswer = num2 - num1;
                    numberText.setText(num2 + " - " + num1);
                }else {
                    correctAnswer = num1 - num2;
                    numberText.setText(num1 + " - " + num2);
                    break;
                }
            case 2:
                correctAnswer = num1 * num2;
                numberText.setText(num1 + " × " + num2);
                break;
            case 3:
                if(num1 < num2){
                    int numEx = num1;
                    num1 = num2;
                    num2 = numEx;
                }
                if(num1%2!=0){
                    num1++;
                }
                if (num2%2!=0){
                    num2++;
                }
                if(num1%num2!=0){
                    correctAnswer = num1 + num2;
                    numberText.setText(num1 + " + " + num2);
                    break;
                }else {
                    correctAnswer = num1 / num2;
                    numberText.setText(num1 + " / " + num2);
                    break;
                }
        }
        for (int i = 0; i < options.length; i++) {
            if (i == this.correctAnswer) {
                if(cansee){
                    options[i].setText(String.valueOf(correctAnswer));
                }else {
                    options[i].setText("#$%^&");
                }

            } else {
                if(cansee){
                    options[i].setText(String.valueOf(random.nextInt(160)));
                }else {
                    options[i].setText("#$%^&");
                }
            }
        }

        enemyAnimator = ObjectAnimator.ofFloat(enemyImage, "translationY", 0f, 100f, 0f);
        enemyAnimator.setDuration(1000);
        enemyAnimator.setRepeatCount(ObjectAnimator.INFINITE);
        enemyAnimator.setRepeatMode(ObjectAnimator.REVERSE);
        enemyAnimator.start();
        backgroundVideo.start();
    }
    private void updateHealthUI() {//update the user interface
        enemyHealthText.setProgress((enemyHealth));
        playerHealthText.setProgress(playerHealth);

        if (enemyHealth <= 0) {
            for (int i = 0; i < options.length; i++) {
                options[i].setVisibility(View.GONE);
            }
            backgroundMusic.stop();
            backgroundVideo.pause();
            countDownTimer.cancel();
            endTime = System.currentTimeMillis();
            playTime = endTime - startTime;
            Toast.makeText(this, "You Win!", Toast.LENGTH_SHORT).show();
            startVideo.findViewById(R.id.stageend);
            startVideo.setVisibility(View.VISIBLE);
            startVideo.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.stagefourwin));
            startVideo.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    dbh.insert(playTime,count);
                    changePage();
                }
            });
            startVideo.start();
        } else if (playerHealth <= 0) {
            for (int i = 0; i < options.length; i++) {
                options[i].setVisibility(View.GONE);
            }
            backgroundMusic.stop();
            backgroundVideo.pause();
            countDownTimer.cancel();
            endTime = System.currentTimeMillis();
            playTime = endTime - startTime;
            Toast.makeText(this, "You Lose!", Toast.LENGTH_SHORT).show();
            startVideo.findViewById(R.id.stageend);
            startVideo.setVisibility(View.VISIBLE);
            startVideo.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.stargefourlose));
            startVideo.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    dbh.insert(playTime,count);
                    changePage();
                }
            });
            startVideo.start();
        }
    }

    private  void changePage(){//move back to stage menu activity
        Intent intent = new Intent(this, StageMenuActivity.class);
        startActivity(intent);
    }

}