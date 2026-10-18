package org.example;

public class Hamster extends Animal implements Herbivore {
    public Hamster(String name, int age){
        super(name, age);
    }
    public String chill(){
        return "I can chill for 8 hours";
    }
    public String toString(){
        return "Hamster name = " + this.getName() + ", age = " + this.getAge() + ". " + chill();
    }
}