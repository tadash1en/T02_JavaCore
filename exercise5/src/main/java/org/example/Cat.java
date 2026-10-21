package org.example;

import java.util.concurrent.TimeUnit;

public class Cat extends Animal{
    public Cat(String name, int age){
        super(name, age);
    }
    public double goToWalk() throws InterruptedException{
        double time = getAge() * 0.25;
        TimeUnit.MILLISECONDS.sleep((long) (time * 1000));
        return time;
    }
    public String toString(){
        return "Cat name = " + this.getName() + ", age = " + this.getAge();
    }
}