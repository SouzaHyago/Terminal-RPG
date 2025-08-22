package org.example.model;

import org.example.moves.Move;

import java.util.List;
import java.util.Random;

public class Enemy extends Character {


    public Enemy(String name,int life, int damage, List<Move> moves, int energy) {
        super(name, life, damage, moves,energy);
    }

    public Move chooseMove(List<Move> moves) {
        if( (double) getLife()/getMaxLife() <= 0.25 && moves.get(3).getCost() <= getEnergy() ) {
            return moves.get(3);
        }else{

            int op = new Random().nextInt(3);
            if(moves.get(op).getCost() > getEnergy()){
                do{
                    op = new Random().nextInt(3);
                }while(moves.get(op).getCost() > getEnergy());
            }
            return moves.get(op);
        }
    }



}
