package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int count = readInt(scanner);
        ArrayList<Animal> pets = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            String type = scanner.nextLine().trim();

            if (!type.equals("dog") && !type.equals("cat") && !type.equals("hamster") && !type.equals("guinea")) {
                System.out.println("Incorrect input. Unsupported pet type");
                continue;
            }
            String name = scanner.nextLine().trim();
            int age = readInt(scanner);
            if (age <= 0) {
                System.out.println("Incorrect input. Age <= 0");
                continue;
            }
            if (type.equals("dog")) {
                pets.add(new Dog(name, age));
            }
            else if (type.equals("cat")) {
                pets.add(new Cat(name, age));
            }
            else if (type.equals("hamster")) {
                pets.add(new Hamster(name, age));
            }
            else {
                pets.add(new GuineaPig(name, age));
            }
        }

        for (int i = 0; i < pets.size(); i++) {
            Animal pet = pets.get(i);
            if (pet instanceof Herbivore) {
                System.out.println(pet);
            }
        }

        for (int i = 0; i < pets.size(); i++) {
            Animal pet = pets.get(i);
            if (pet instanceof Omnivore) {
                System.out.println(pet);
            }
        }
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            try{
                return Integer.parseInt(scanner.nextLine().trim());
            }
            catch(NumberFormatException e) {
                System.out.println("Could not parse a number. Please, try again");
            }
        }
    }
}
