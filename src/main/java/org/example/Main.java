package org.example;


import org.example.model.Enemy;
import org.example.model.Hero;
import org.example.moves.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Move> moves = new ArrayList<>();
        moves.add(new Punch(1));
        moves.add(new Shot(2));
        moves.add(new Fodase(3));
        moves.add(new Heal(4));


        Hero hero = new Hero("Hero",20,1,moves,10);
        Enemy enemy = new Enemy("Goblin",20,1,moves,10);



        int round = 0;

        while ( hero.isAlive() && enemy.isAlive() ) {



            System.out.println("-----Round: " + round);
            System.out.println(" ");

            UI.drawLife(hero.getName(), hero.getLife(), hero.getMaxLife(), 10);
            UI.drawLife(enemy.getName(), enemy.getLife(), enemy.getMaxLife(), 10);

            UI.drawEnergy(hero,10);
            UI.drawEnergy(enemy,10);

            System.out.print("Choose a Move:\n0 - " + hero.getMoves().getFirst().getName() + " - cost: " + hero.getMoves().getFirst().getCost() + "\n1 - " + hero.getMoves().get(1).getName() +  " - cost: " + hero.getMoves().get(1).getCost() + "\n2 - " + hero.getMoves().get(2).getName() + " - cost: " + hero.getMoves().get(2).getCost() + "\n3 - " + hero.getMoves().getLast().getName() + " - cost: " + hero.getMoves().getLast().getCost() + "\n");
            int op = scanner.nextInt();
            if(hero.getMoves().get(op).getCost() > hero.getEnergy()){
                do{
                    System.out.print("You don't enough Energy!\nChoose a Move:\n0 - Punch\n1 - Gun Shot\n2 - Heal\n3 - Growl\n");
                    op = scanner.nextInt();
                }while(hero.getMoves().get(op).getCost() > hero.getEnergy());
            }

            hero.takeTurn(hero,enemy,hero.getMoves().get(op));

            if (enemy.isAlive()){
                enemy.takeTurn(enemy,hero, enemy.chooseMove(moves));
            }


            hero.setEnergy(hero.getEnergy() < hero.getMaxEnergy() ? hero.getEnergy() + 1: hero.getEnergy());
            enemy.setEnergy(enemy.getEnergy() < enemy.getMaxEnergy() ? enemy.getEnergy() + 1 : enemy.getEnergy());





            round++;


        }

        System.out.println( hero.isAlive() ? "Hero Wins! " : "Hero Loses!" );




    }
}
