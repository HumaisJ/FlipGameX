package com.my.flipgamex;

import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EasyAvtivity extends AppCompatActivity {

    //fancy stuff - I took help in them
    List<Integer> cards;
    TextView timerText;
    CountDownTimer timer;
    MediaPlayer mp;
    SharedPreferences prefs;

    //Buttons, same logic from my other two programs
    private static final int[] BUTTON_IDS = {
            R.id.eb1, R.id.eb2, R.id.eb3, R.id.eb4,
            R.id.eb5, R.id.eb6, R.id.eb7, R.id.eb8,
            R.id.eb9, R.id.eb10, R.id.eb11, R.id.eb12
    };
    ImageButton[] buttons = new ImageButton[12];

    //the game logic buttons
    int firstCard = -1;
    int secondCard = -1;
    int score = 0;
    public int rightflips = 0, wrongflips = 0;
    boolean busy = false;
    int bestTime;
    long startTime;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        //premade stuff
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_easy);

        //timer
        startTime = System.currentTimeMillis();
        //this is
        prefs = getSharedPreferences("GameRecords", MODE_PRIVATE);
        bestTime = prefs.getInt("best_easy_time", Integer.MAX_VALUE);

        timerText = findViewById(R.id.time);
        cards = new ArrayList<>();


        //adding cards to the list and duplicating them to make pairs
        cards.add(R.drawable.eleven);
        cards.add(R.drawable.thirteen);
        cards.add(R.drawable.fourteen);
        cards.add(R.drawable.four);
        cards.add(R.drawable.five);
        cards.add(R.drawable.seven);

        //duplication
        cards.addAll(cards);

        //shuffeling for randomness
        Collections.shuffle(cards);

        //um dunno
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.easyA), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        //getting buttons and giving them tags so I know where I am
        for (int i = 0; i < BUTTON_IDS.length; i++) {
            buttons[i] = findViewById(BUTTON_IDS[i]);
            if (buttons[i] != null) {
                buttons[i].setTag(i);  // THIS was missing
                buttons[i].setOnClickListener(this::onCardClick);
            }
        }

        //starting the timer
        timer = new CountDownTimer(60000, 1000) {

            public void onTick(long millisUntilFinished) {

                int seconds = (int) (millisUntilFinished / 1000);
                timerText.setText(String.valueOf(seconds));

            }
            public void onFinish() {

                timerText.setText("0");
                showAlertDialog("Time Over!");

            }

        }.start();
    }


    //the one function that is working and I know
    private void onCardClick(View view) {

        if (busy) return;

        //sound effect
        mp = MediaPlayer.create(this, R.raw.clickclose);
        mp.start();

        int position = (int) view.getTag();
        if(position == firstCard) return;

        ImageButton button = (ImageButton) view;
        button.setImageResource(cards.get(position));

        if(firstCard==-1)
        {
            firstCard = position;
        }
        else
        {
            secondCard = position;
            if(cards.get(secondCard).equals(cards.get(firstCard)))
            {
                buttons[firstCard].setEnabled(false);
                buttons[secondCard].setEnabled(false);
                rightflips ++;
                score++;
                firstCard = -1;
                secondCard = -1;

                if(score == 6)
                {
                    timer.cancel();
                    long endTime = System.currentTimeMillis();
                    long timeTaken = (endTime - startTime) / 1000;
                    SharedPreferences.Editor editor = prefs.edit();
                    if(timeTaken < bestTime)
                    {
                        editor.putInt("best_easy_time", (int) timeTaken);
                    }
                    editor.putInt("best_easy_rightflips", rightflips);
                    editor.putInt("best_easy_wrongflips", wrongflips);
                    editor.apply();
                    showAlertDialog("You did it in " + timeTaken + " seconds!");

                }
                return;
            }
            else
            {
                busy = true;

                new Handler().postDelayed(() -> {

                    buttons[firstCard].setImageResource(R.drawable.cb3);
                    buttons[secondCard].setImageResource(R.drawable.cb3);

                    firstCard = -1;
                    secondCard = -1;

                    busy = false;

                }, 800);
                wrongflips++;
            }
        }

    }

    //For dialogue box and all
    private void showAlertDialog(String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Game Over")
                .setMessage(message)
                .setCancelable(false)
                .setPositiveButton("Play Again", (dialog, id) -> {
                    dialog.dismiss();
                    recreate(); // Restart the activity cleanly
                })
                .setNegativeButton("Exit", (dialog, id) -> finish());
        builder.create().show();
        mp = MediaPlayer.create(this, R.raw.videogame);
        mp.start();

        mp.setOnCompletionListener(mediaPlayer -> {
            mediaPlayer.release();
        });
    }
}