package org.example;

import java.util.concurrent.TimeUnit;

public class Dog extends Animal{
    public Dog(String name, int age){
        super(name, age);
    }
    public double goToWalk() throws InterruptedException{
        double time = getAge() * 0.5;
        TimeUnit.MILLISECONDS.sleep((long) (time * 1000));
        return time;
    }
    public String toString(){
        return "Dog name = " + this.getName() + ", age = " + this.getAge();
    }
}