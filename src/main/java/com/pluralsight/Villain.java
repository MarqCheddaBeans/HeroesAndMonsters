package com.pluralsight;

import java.util.Random;

public class Villain extends SuperPerson{


    public Villain(String name, int health, int blight){

        super(name, health);

        this.experiencePoints = blight;

    }

    @Override
    public void fight(SuperPerson opponent){

        //generate that random number for inflicted damage
        Random rand = new Random();

        //return the whole number between 0-101
        int baseDamage = rand.nextInt(101);

        //add buff to players damage based on their experiencePoints
        int totalDamage = baseDamage + this.experiencePoints;

        //determine if we missed or hit
        if (baseDamage == 0){
            System.out.println(this.getName() + " tries something truly sinister. The hero sidesteps politely");
        } else{
            System.out.println(this.getName() + " uppercuts " + opponent.getName() + " into a brief existential crisis --" + totalDamage + " damage--");

            opponent.takeDamage(totalDamage);
        }

    }
}

