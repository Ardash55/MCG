package org.example;

public class Player {
    int health;
    int energy;
    int food;
    int water;

    Player(int health, int energy, int food, int water) {
        this.health = health;
        this.energy = energy;
        this.food = food;
        this.water = water;
    }

    int getHealth() {return this.health;}
    int getEnergy() {return this.energy;}
    int getFood() {return this.food;}
    int getWater() {return this.water;}
}
