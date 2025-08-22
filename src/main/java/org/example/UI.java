package org.example;

import org.example.model.Character;

public class UI {
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";
    private static final String CIAN = "\u001B[36m";


    public  static void drawEnergy(Character c,int barLength) {
        double percent = (double) c.getEnergy()/c.getMaxEnergy();
        int filled = (int) (barLength * percent);
        int empty = barLength - filled;

        String bar = CIAN + "[" + "*".repeat(Math.max(0, filled)) + " ".repeat(Math.max(0, empty)) + "]" + RESET;
        System.out.println(c.getName() + " Energy: " + bar + " (" + c.getEnergy() + "/" + c.getMaxEnergy() + ")");

    }



    public static void drawLife(String name, int currentLife, int maxLife, int barLength) {
        double percent = (double)currentLife / maxLife;

        String color;

        if (percent > 0.5) {
            color = GREEN;
        }else if (percent > 0.25) {
            color = YELLOW;
        }else {
            color = RED;
        }

        int filled = (int) (barLength * percent);
        int empty = barLength - filled;
        String bar = color + "[" +
            "#".repeat(Math.max(0, filled)) +
            " ".repeat(Math.max(0, empty)) +
            "]" + RESET;

        System.out.println(name + " Life: " + bar + " (" + currentLife + "/" + maxLife + ")");
    }
}
