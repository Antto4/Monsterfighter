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
import com.example.monstergame.Skeleton;
import com.example.monstergame.Vampire;
import com.example.monstergame.FightMonstersActivity;
import com.example.monstergame.R;

public class ShowMonsterFragment extends Fragment {
    private Monster monster;
    private TextView nameText;
    private TextView lifeText;
    private ImageView monsterImage;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.show_monster_fragment, container, false);

        nameText = view.findViewById(R.id.MonsterNameText);
        lifeText = view.findViewById(R.id.MonsterLifeText);
        monsterImage = view.findViewById(R.id.MonsterImage); // Find once in onCreateView
        Button attackBtn = view.findViewById(R.id.AttackMonsterButton);

        monster = GameManager.getInstance().generateMonster();
        updateUI();

        attackBtn.setOnClickListener(v -> {
            GameManager.getInstance().getPlayer().attack(monster);

            if (GameManager.getInstance().getPlayer().getScore() >= 100) {
                if (getActivity() instanceof FightMonstersActivity) {
                    ((FightMonstersActivity) getActivity()).enableBossButton();
                }
            }

            if (monster.getLife() <= 0) {
                monster = GameManager.getInstance().generateMonster();
            }

            updateUI();
        });

        return view;
    }

    private void updateUI() {
        if (monster != null) {
            nameText.setText(monster.getName());
            lifeText.setText("Elämä: " + monster.getLife() + "/" + monster.getMaxLife());

            if (monster instanceof Skeleton) {
                monsterImage.setImageResource(R.drawable.skeleton);
            } else if (monster instanceof Vampire) {
                monsterImage.setImageResource(R.drawable.vampire);
            } else {
                monsterImage.setImageResource(android.R.drawable.stat_notify_error);
            }
        }

    }

}