package com.pluralsight;

public class CityZ {

    public static void main(String[] args) {

        SuperPerson hero = new SuperPerson("MarqCheddaBeans", 100);

        SuperPerson villian = new SuperPerson("Broly",250);

        hero.fight(villian);

        hero.getStatus();

        //hero.takeDamage(1);

        hero.takeDamage(150);

        hero.getStatus();


    }

}
