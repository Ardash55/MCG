package org.example;
import java.util.Scanner;

public class Game {
    Player player = new Player(100, 100, 100, 100);
    Module module = new Module(100, 100, 100, 100);
    int sole = 1;
    Scanner sc = new Scanner(System.in);

   public void start() {
       while (player.isAlive()) {
           System.out.println("=== СОЛ " + sole + " ===");
           action();
       }

       System.out.println("Марк погиб на " + sole + " сол");
    }

    public void nextSole() {
       sole ++;
       player.consumeFood(20);
       player.consumeWater(40);
       printStatus();
    }

    public void printStatus() {
       System.out.println("Еда: " + player.getFood());
       System.out.println("Вода: " + player.getWater());
    }

    public void action() {
       System.out.println("1. Закончить сол");

       int choice = sc.nextInt();

       switch (choice) {
           case 1 -> nextSole();
       }
    }
}
