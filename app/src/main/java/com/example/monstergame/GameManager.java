package com.example.monstergame;

import java.util.Random;

public class GameManager {
    private static GameManager instance;
    private Player player;
    private Monster latestMonster;
    private Random random;

    private GameManager() {
        player = new Player();
        random = new Random();
    }
    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }
    public Player getPlayer() {
        return player;
    }
    public Monster generateMonster() {
        if (random.nextBoolean()) {
            latestMonster = new Vampire();
        } else {
            latestMonster = new Skeleton();
        }
        return latestMonster;
    }
    public Monster getLatestMonster() {
        return latestMonster;
    }

}