package ru.javarush.module2.island.entity.animal.herbivore;

import ru.javarush.module2.island.entity.animal.Herbivore;

public class Horse extends Herbivore {

    public Horse(double weight, int maxCountPerCell, int maxSpeed, double foodNeeded) {
        super(weight, maxCountPerCell, maxSpeed, foodNeeded);
    }

    @Override
    public void eat() {

    }
}
