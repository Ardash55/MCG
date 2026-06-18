package org.example;

public class Module {
   private int oxygen;
   private int food;
   private int water;
   private int energy;

    Module(int oxygen, int food, int water, int energy) {
        this.oxygen = oxygen;
        this.food = food;
        this.water = water;
        this.energy = energy;
    }

    int getOxygen() {return this.oxygen;}
    int getFood() {return this.food;}
    int getWater() {return this.water;}
    int getEnergy() {return this.energy;}
}
