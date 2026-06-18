package org.example;

public class Player {
   private int health;
   private int energy;
   private int food;
   private int water;

    Player(int health, int energy, int food, int water) {
        this.health = health;
        this.energy = energy;
        this.food = food;
        this.water = water;
    }

   public int getHealth() {return this.health;}
   public int getEnergy() {return this.energy;}
   public int getFood() {return this.food;}
   public int getWater() {return this.water;}

    public void consumeFood(int amount) {
        this.food -= amount;
        if (this.food < 0) this.food = 0;
    }

    public void consumeWater(int amount) {
        this.water -= amount;
        if (this.water < 0) this.water = 0;
    }

   public boolean isAlive() {
        return (health > 0 && food > 0 && water > 0);
    }
}
