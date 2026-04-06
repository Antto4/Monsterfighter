package com.example.monstergame.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.monstergame.GameManager;
import com.example.monstergame.Monster;
import com.example.monstergame.R;

public class BossFightFragment extends Fragment {

    private Monster bossMonster;
    private TextView bossText;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.boss_fight_fragment, container, false);

        bossText = view.findViewById(R.id.BossText);
        Button attackBossBtn = view.findViewById(R.id.AttackBossButton);
        ImageView bossImage = view.findViewById(R.id.BossImage);
        bossImage.setImageResource(R.drawable.robot);

        bossMonster = new Monster(150, "Robotti") {
            private boolean healedOnce = false;

            @Override
            public void takeDamage(int damage) {
                super.takeDamage(damage);

                if (this.life < (this.maxLife / 2) && !healedOnce) {
                    this.life = this.maxLife;
                    healedOnce = true;
                }

                if (this.life < 0) {
                    this.life = 0;
                }
            }
        };

        updateBossUI();

        attackBossBtn.setOnClickListener(v -> {
            GameManager.getInstance().getPlayer().attack(bossMonster);
            updateBossUI();
        });

        return view;
    }

    private void updateBossUI() {
        bossText.setText(bossMonster.getName() + ": " + bossMonster.getLife() + "/" + bossMonster.getMaxLife());
    }

}