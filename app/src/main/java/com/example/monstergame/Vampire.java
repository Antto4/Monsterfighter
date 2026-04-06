package com.example.monstergame;

import java.util.Random;

public class Vampire extends Monster {
    private static String[] names = {"Dracula", "Vampyyri", "Verenimijä"};

    public Vampire() {
        super(new Random().nextInt(30) + 20, names[new Random().nextInt(names.length)]);
    }

}