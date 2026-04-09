package ru.javarush.module2.island.entity.animal;

public abstract class Predator extends Animal {

    public Predator(double weight, int maxCountPerCell, int maxSpeed, double foodNeeded) {
        super(weight, maxCountPerCell, maxSpeed, foodNeeded);
    }
}
