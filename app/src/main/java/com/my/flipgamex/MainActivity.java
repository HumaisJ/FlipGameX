package com.my.flipgamex;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button easy, mid, hard, stats;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        easy = findViewById(R.id.casualbtn);
        mid = findViewById(R.id.moderatebtn);
        hard = findViewById(R.id.challengebtn);
        stats = findViewById(R.id.button4);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        easy.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v)
            {
                MediaPlayer mp = MediaPlayer.create(MainActivity.this, R.raw.moderntech);
                mp.start();

                Intent i = new Intent(MainActivity.this, EasyAvtivity.class);
                startActivity(i);
            }
        });

        mid.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v)
            {
                MediaPlayer mp = MediaPlayer.create(MainActivity.this, R.raw.moderntech);
                mp.start();

                Intent i = new Intent(MainActivity.this, MidActivity.class);
                startActivity(i);
            }
        });

        hard.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v)
            {
                MediaPlayer mp = MediaPlayer.create(MainActivity.this, R.raw.moderntech);
                mp.start();

                Intent i = new Intent(MainActivity.this, HardActivity.class);
                startActivity(i);
            }
        });

        stats.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v)
            {
                MediaPlayer mp = MediaPlayer.create(MainActivity.this, R.raw.moderntech);
                mp.start();

                Intent i = new Intent(MainActivity.this, StatsActivity.class);
                startActivity(i);
            }
        });
    }

    //adding sound effects cause why not
    public void playSound(View view) {
        MediaPlayer mp = MediaPlayer.create(this, R.raw.moderntech);
        mp.start();

        mp.setOnCompletionListener(mediaPlayer -> {
            mediaPlayer.release();
        });
    }
}