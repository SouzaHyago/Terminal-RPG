package org.example.model;

import org.example.moves.Move;
import org.example.moves.Punch;

import java.util.ArrayList;
import java.util.List;

public class Character {
    private final String name;
    private int maxLife;
    private int life;
    private int damage;
    private List<Move> moves = new ArrayList<>();
    private int maxEnergy;
    private int energy;


    //Constructor
    public Character(String name, int maxLife, int damage, List<Move> moves, int maxEnergy) {
        this.name = name;
        this.maxLife = maxLife;
        this.life = maxLife;
        this.damage = damage;
        this.moves = moves;
        this.maxEnergy = maxEnergy;
        this.energy = maxEnergy;
    }

    //Methods
    public void takeDamage(int damage) {
        this.life -= damage;
    }

    public boolean isAlive() {
        return life > 0;
    }

    public void addMove(Move move) {
        this.moves.add(move);
    }

    public void takeTurn(Character user,Character target,Move move) {

        move.apply(user,target);
    }




    //Getters & Setters

    public String getName() {
        return name;
    }

    public int getLife() {
        return life;
    }

    public void setLife(int life) {
        this.life = life;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public int getMaxLife() {
        return maxLife;
    }
    public void setMaxLife(int maxLife) {
        this.maxLife = maxLife;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public void setMaxEnergy(int maxEnergy) {
        this.maxEnergy = maxEnergy;
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }




}
