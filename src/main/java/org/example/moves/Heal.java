package org.example.moves;

import org.example.model.Character;

public class Heal extends Move {

    private final int efficiency;

    public Heal (int efficiency) {
        super("Heal","Heals x points of life",2);
        this.efficiency = efficiency;
    }

    @Override
    public void apply(Character user, Character target) {
        if(user.getMaxLife() == user.getLife()) {
            System.out.println("\u001B[33m"+"Stop being Dumb. You're already full HP!!\u001B[0m");
            return;
        }


        int heal = user.getLife() + efficiency > user.getMaxLife() ? efficiency - ((user.getLife() + efficiency) - user.getMaxLife())  : efficiency;
        user.setLife(user.getLife()+heal);
        user.setEnergy(user.getEnergy() - getCost());
        System.out.println("\u001B[32m"+user.getName() + " heals " + user.getName() + " for " + heal + " HP!\u001B[0m");

    }
}
