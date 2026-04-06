package com.example.monstergame;

import java.util.Random;

public class Skeleton extends Monster {
    private static String[] names = {"Luukasa", "Kaliseva", "Luuranko"};

    public Skeleton() {
        super(new Random().nextInt(20) + 10, names[new Random().nextInt(names.length)]);
    }

}