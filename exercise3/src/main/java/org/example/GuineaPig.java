package org.example;

public class GuineaPig extends Animal implements Herbivore {
    public GuineaPig(String name, int age){
        super(name, age);
    }
    public String chill(){
        return "I can chill for 12 hours";
    }
    public String toString(){
        return "GuineaPig name = " + this.getName() + ", age = " + this.getAge() + ". " + chill();
    }
}