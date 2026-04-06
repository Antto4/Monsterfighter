package com.example.monstergame;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button fightButton = findViewById(R.id.FightMonstersActivityButton);
        fightButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FightMonstersActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        TextView scoreText = findViewById(R.id.PlayerScoreText);
        int score = GameManager.getInstance().getPlayer().getScore();
        scoreText.setText("Pisteet: " + score);
    }
}