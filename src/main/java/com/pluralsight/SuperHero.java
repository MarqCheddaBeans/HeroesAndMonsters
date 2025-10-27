package com.pluralsight;

import java.util.Random;

public class SuperHero extends SuperPerson {

    public SuperHero(String name, int health, int powerLevel) {
        //since the parent knows what to do with this data, pass it to the parent constructor
        super(name, health);

        //deal with the custom hero stuff
        this.experiencePoints = powerLevel;

    }

    @Override
    public void fight(SuperPerson opponent) {

        //generate a random number of damage it inflict
        Random rand = new Random();
        //return a whole number between 0-101 inclusive of the 0 but not the 101
        int baseDamage = rand.nextInt(101);

        //make the total damage interesting by taking into account our power level
        int totalDamage = baseDamage + this.experiencePoints;

        //determine if we missed or hit based on the baseDamage, 0 based damage = we missed
        if (baseDamage == 0) {
            System.out.println(this.getName() + " Swings heroically and misses because that happens sometimes");
        } else {
            System.out.println(this.getName() + " lands a super punch on " + opponent.getName() + " and caused " + totalDamage + " damage!");

            //actually cause the damage to the opponent
            opponent.takeDamage(totalDamage);
        }

    }
}