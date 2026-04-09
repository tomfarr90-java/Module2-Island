package ru.javarush.module2.island.entity.animal.predator;

import ru.javarush.module2.island.entity.animal.Predator;

public class Eagle extends Predator {

    public Eagle(double weight, int maxCountPerCell, int maxSpeed, double foodNeeded) {
        super(weight, maxCountPerCell, maxSpeed, foodNeeded);
    }

    @Override
    public void eat() {

    }
}
