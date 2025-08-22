package org.example.moves;

import org.example.model.Character;

public class Fodase extends Move {
    private final int damage;

    public Fodase(int damage) {
        super("Foda-se","Manda o inimigo se fuder",4);
        this.damage = damage;
    }

    @Override
    public void apply(Character user, Character target) {
        target.setLife(target.getLife() -  damage);
        user.setEnergy(user.getEnergy() - getCost());
        System.out.println("\u001B[31m"+user.getName() + " uses Fodase on " + target.getName() + " and deals " + damage + " damage!\u001B[0m");

    }
}
