package org.example.moves;

import org.example.model.Character;

public abstract class Move {
     private final String  name;
     private final String description;
     private int cost;



    public Move(String name, String description, int cost) {
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public abstract void apply(Character user, Character target);
}


