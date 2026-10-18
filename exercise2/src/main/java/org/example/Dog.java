package org.example;
import java.util.Locale;

public class Dog extends Animal {
    public Dog(String name, int age, double mass){
        super(name, age, mass);
    }

    public double getFeedInfoKg() {
        return this.getMass()*0.3;
    }
    public String toString(){
        return "Dog name = " + this.getName() + ", age = " + this.getAge() + ", mass = " + String.format(Locale.US, "%.2f", this.getMass()) + ", feed = " + String.format(Locale.US, "%.2f", this.getFeedInfoKg());
    }
}