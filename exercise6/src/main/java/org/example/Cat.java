package org.example;

public class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }
    public String toString() {
        return "Cat name = " + this.getName() + ", age = " + this.getAge();
    }
}