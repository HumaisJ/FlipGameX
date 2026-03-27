package com.my.flipgamex;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class StatsActivity extends AppCompatActivity {

    TextView easyStat, midStat, hardStat, totalFlip, matchFlip, wrongFlip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_stats);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.statA), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Link TextViews
        easyStat = findViewById(R.id.easystat);
        midStat = findViewById(R.id.midstat);
        hardStat = findViewById(R.id.hardstat);
        totalFlip = findViewById(R.id.totalflip);
        matchFlip = findViewById(R.id.matchflip);
        wrongFlip = findViewById(R.id.wrongflip);

        loadStats();
    }

    private void loadStats() {
        SharedPreferences prefs = getSharedPreferences("GameRecords", MODE_PRIVATE);

        // Fetch times (default = 0 if no record yet)
        int bestEasyTime = prefs.getInt("best_easy_time", 0);
        int bestMidTime = prefs.getInt("best_mid_time", 0); // You'll need to save mid like easy
        int bestHardTime = prefs.getInt("best_hard_time", 0);

        // Fetch flips
        int easyRightFlips = prefs.getInt("best_easy_rightflips", 0);
        int midRightFlips = prefs.getInt("best_mid_rightflips", 0);
        int hardRightFlips = prefs.getInt("best_hard_rightflips_h", 0);

        int easyWrongFlips = prefs.getInt("best_easy_wrongflips", 0);
        int midWrongFlips = prefs.getInt("best_mid_wrongflips", 0);
        int hardWrongFlips = prefs.getInt("best_easy_wrongflips_h", 0);

        // Calculate totals
        int matchFlips = easyRightFlips+midRightFlips+hardRightFlips;
        int wrongFlips = easyWrongFlips+midWrongFlips+hardWrongFlips;
        int totalFlips = matchFlips+wrongFlips;

        // Update UI
        easyStat.setText("Best Casual: " + bestEasyTime + " sec");
        midStat.setText("Best Moderate: " + bestMidTime + " sec");
        hardStat.setText("Best Challenge: " + bestHardTime + " sec");

        totalFlip.setText("Total Flips: " + totalFlips);
        matchFlip.setText("Match Flips: " + matchFlips);
        wrongFlip.setText("Wrong Flips: " + wrongFlips);
    }
}