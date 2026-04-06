package com.example.monstergame;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.example.monstergame.fragments.ShowMonsterFragment;
import com.example.monstergame.fragments.BossFightFragment;

public class FightMonstersActivity extends AppCompatActivity {

    private Button bossButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fight_monsters_activity);

        Button showMonsterBtn = findViewById(R.id.ShowMonsterFragmentButton);
        bossButton = findViewById(R.id.BossFightFragmentButton);
        Button returnBtn = findViewById(R.id.ReturnFromFightButton);

        bossButton.setEnabled(false);

        showMonsterBtn.setOnClickListener(v -> switchFragment(new ShowMonsterFragment()));
        bossButton.setOnClickListener(v -> switchFragment(new BossFightFragment()));
        returnBtn.setOnClickListener(v -> finish());
    }

    private void switchFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.FightMonstersFrame, fragment)
                .commit();
    }

    public void enableBossButton() {
        if (bossButton != null) {
            bossButton.setEnabled(true);
        }
    }

}