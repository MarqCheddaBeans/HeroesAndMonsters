package com.pluralsight;

public class CityZ {

    public static void main(String[] args) {

        SuperHero hero = new SuperHero("MarqCheddaBeans", 100,25);

        Villain villain = new Villain("Broly",250,20);

        System.out.println("------------------------------");
        System.out.println(hero.getName() + " vs " + villain.getName());
        System.out.println("------------------------------\n");

        int round = 1;
        while(hero.isAlive() && villain.isAlive()){
            System.out.println("--------------------");
            System.out.println("Round " + round);
            System.out.println("--------------------");

            hero.fight(villain);
            System.out.println();

            if(villain.isAlive()){
                villain.getStatus();
            }

            System.out.println();

            villain.fight(hero);
            System.out.println();

            if(hero.isAlive()){
                hero.getStatus();
            }
            System.out.println();

            round++;
        }

        System.out.println("------------------------------");
        System.out.println("Battle Recap!");
        System.out.println("------------------------------");

        hero.getStatus();
        villain.getStatus();

        System.out.println();
        if(hero.isAlive()){
            System.out.println(hero.getName() + " is the winner!!");
        } else{
            System.out.println(villain.getName() + " is the winner!");
        }





    }

}
