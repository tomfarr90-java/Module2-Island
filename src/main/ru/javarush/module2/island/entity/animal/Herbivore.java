package ru.javarush.module2.island.entity.animal;

public abstract class Herbivore extends Animal {

    public Herbivore(double weight, int maxCountPerCell, int maxSpeed, double foodNeeded) {
        super(weight, maxCountPerCell, maxSpeed, foodNeeded);
    }
}
