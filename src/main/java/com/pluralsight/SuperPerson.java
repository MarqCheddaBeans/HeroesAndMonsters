package com.pluralsight;

public class SuperPerson {

    //Create properties for class
    protected String name;
    protected int health;
    protected int experiencePoints;

    //Create constructor to create instance of our super person
    public SuperPerson(String name, int health) {
        this.name = name;
        this.health = health;
    }

    //method to determine if the super person is alive
    public boolean isAlive(){
        return this.health > 0;
    }

    //Method allows super person to take damage
    public void takeDamage(int amountOfDamage){

        //Take damage to health
        this.health-= amountOfDamage;

        System.out.println("Woa! what the hell was that?? --" +  amountOfDamage + " damage received --");

        //prevent negative health
        if(!isAlive()){
            this.health = 0;
            System.out.println(this.name + " got bodied ngl");
        }

    }

    //this method will allow this super person to fight another super person
    public void fight(SuperPerson opponent){

        System.out.println(this.name + " is ready to fight opponent: " + opponent.getName());

    }

    public void getStatus(){
        String stat = (this.getName() + " has: " + this.getHealth() + " health!");
        System.out.println(stat);
    }

    //getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getExperiencePoints() {
        return experiencePoints;
    }

    public void setExperiencePoints(int experiencePoints) {
        this.experiencePoints = experiencePoints;
    }
}
