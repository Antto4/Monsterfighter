package com.example.monstergame;

public abstract class Monster {
    protected String name;
    protected int life;
    protected int maxLife;

    public Monster(int maxLife, String name) {
        this.maxLife = maxLife;
        this.life = maxLife;
        this.name = name;
    }

    public void takeDamage(int damage) {
        this.life -= damage;
    }

    public int getLife() {
        return life;
    }

    public String getName() {
        return name;
    }

    public int getMaxLife() {
        return maxLife;
    }

}