package org.example;

import java.util.List;

public class AnimalIterator implements BaseIterator<Animal> {
    private List<Animal> animals;
    private int index;

    public AnimalIterator(List<Animal> animals) {
        this.animals = animals;
        this.index = 0;
    }
    public Animal next() {
        Animal animal = animals.get(index);
        index++;
        return animal;
    }
    public boolean hasNext() {
        return index < animals.size();
    }
    public void reset() {
        index = 0;
    }
}