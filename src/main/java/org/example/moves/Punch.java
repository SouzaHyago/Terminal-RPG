package org.example.moves;
import  org.example.model.Character;

public class Punch extends Move {

    private int damage;

    public Punch(int damage) {
        super("Punch", "A strong physical attack.",0);
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }
    public void setDamage(int damage) {
        this.damage = damage;
    }



    @Override
    public void apply(Character user, Character target){
        target.takeDamage(damage);
        user.setEnergy(user.getEnergy() - getCost());
        System.out.println("\u001B[31m"+user.getName() + " punches " + target.getName() + " for " + damage + " damage!\u001B[0m");
    }


}
