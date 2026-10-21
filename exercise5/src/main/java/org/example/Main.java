package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = readInt(scanner);
        List<Animal> pets = new ArrayList<>();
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
            if (type.equals("dog")) {
                pets.add(new Dog(name, age));
            } else {
                pets.add(new Cat(name, age));
            }
        }

        long programStart = System.currentTimeMillis();
        List<Thread> threads = new ArrayList<>();

        for(int i = 0; i < pets.size(); i++) {
            Animal pet = pets.get(i);
            Thread thread = new Thread(new Runnable() {
                public void run(){
                    long start = System.currentTimeMillis();
                    double walkTime = 0;
                    try{
                        walkTime = pet.goToWalk();
                    }
                    catch(InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    long end = start + (long) (walkTime * 1000);
                    System.out.println(String.format(Locale.US, "%s, start time = %.2f, end time = %.2f", pet, (start - programStart) / 1000.0, (end - programStart) / 1000.0));
                }
            });
            thread.start();
            threads.add(thread);
        }

        for (int i = 0; i < threads.size(); i++) {
            Thread thread = threads.get(i);
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Could not parse a number. Please, try again");
            }
        }
    }
}