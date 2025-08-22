package org.example.moves;

import org.example.model.Character;

public class Shot extends Move {
    private final int damage;

    public Shot(int damage) {
        super("Shot","Shot the enemy",2);
        this.damage = damage;
    }


    @Override
    public void apply(Character user, Character target) {
        target.setLife(target.getLife() -  damage);
        user.setEnergy(user.getEnergy() - getCost());
        System.out.println("\u001B[31m"+user.getName() + " shoots " + target.getName() + " for " + damage + " damage!\u001B[0m");

    }
}
