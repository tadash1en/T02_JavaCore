package org.example;

import java.util.Locale;

public class Cat extends Animal {
    public Cat(String name, int age, double mass){
        super(name, age, mass);
    }

    public double getFeedInfoKg() {
        return this.getMass()*0.1;
    }
    public String toString(){
        return "Cat name = " + this.getName() + ", age = " + this.getAge() + ", mass = " + String.format(Locale.US, "%.2f", this.getMass()) + ", feed = " + String.format(Locale.US, "%.2f", this.getFeedInfoKg());
    }
}