package org.example;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = readInt(scanner);

        List<Animal> pets = IntStream.range(0, count)
                .mapToObj(i -> readAnimal(scanner))
                .filter(pet -> pet != null)
                .collect(Collectors.toList());

        pets.stream()
                .map(pet -> increaseAge(pet))
                .forEach(pet -> System.out.println(pet));
    }

    private static Animal readAnimal(Scanner scanner) {
        String type = scanner.nextLine().trim();
        if (!type.equals("dog") && !type.equals("cat")) {
            System.out.println("Incorrect input. Unsupported pet type");
            return null;
        }
        String name = scanner.nextLine().trim();
        int age = readInt(scanner);
        if (age <= 0) {
            System.out.println("Incorrect input. Age <= 0");
            return null;
        }
        if (type.equals("dog")) {
            return new Dog(name, age);
        }
        return new Cat(name, age);
    }

    private static Animal increaseAge(Animal pet) {
        if (pet.getAge() <= 10) {
            return pet;
        }
        if (pet instanceof Dog) {
            return new Dog(pet.getName(), pet.getAge() + 1);
        }
        return new Cat(pet.getName(), pet.getAge() + 1);
    }

    private static int readInt(Scanner scanner) {
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("Could not parse a number. Please, try again");
            return readInt(scanner);
        }
    }
}