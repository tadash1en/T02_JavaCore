package org.example;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = readInt(scanner);
        ArrayList<Animal> pets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            String type = scanner.nextLine().trim();
            if (!type.equals("dog") && !type.equals("cat")) {
                System.out.println("Incorrect input. Unsupported pet type");
                continue;
            }
            String name = scanner.nextLine().trim();
            int age = readInt(scanner);
            if (age <= 0) {
                System.out.println("Incorrect input. Age <= 0");
                continue;
            }
            double mass = readDouble(scanner);
            if (mass <= 0) {
                System.out.println("Incorrect input. Mass <= 0");
                continue;
            }
            if (type.equals("dog")) {
                pets.add(new Dog(name, age, mass));
            }
            else {
                pets.add(new Cat(name, age, mass));
            }
        }
        for (int i=0; i<pets.size(); i++){
            Animal pet = pets.get(i);
            System.out.println(pet);
        }
    }
    private static int readInt(Scanner scanner){
        while(true){
            try{
                return Integer.parseInt(scanner.nextLine().trim());
            }
            catch(NumberFormatException e){
                System.out.println("Could not parse a number. Please, try again");
            }
        }
    }
    private static double readDouble(Scanner scanner){
        while(true){
            try{
                return Double.parseDouble(scanner.nextLine().trim());
            }
            catch(NumberFormatException e){
                System.out.println("Could not parse a number. Please, try again");
            }
        }
    }
}