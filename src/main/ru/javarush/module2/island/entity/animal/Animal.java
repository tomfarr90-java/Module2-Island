

























































































































package ru.javarush.module2.island.entity.animal;

import ru.javarush.module2.island.entity.Movable;
import ru.javarush.module2.island.entity.Reproducible;

import java.util.concurrent.ThreadLocalRandom;

public abstract class Animal implements Movable, Reproducible {
    private final double weight;
    private final int maxCountPerCell;
    private final int maxSpeed;
    private final double foodNeeded;

    private double currentSatiety;
    private boolean isAlive = true;

    public Animal(double weight, int maxCountPerCell, int maxSpeed, double foodNeeded) {
        this.weight = weight;
        this.maxCountPerCell = maxCountPerCell;
        this.maxSpeed = maxSpeed;
        this.foodNeeded = foodNeeded;
        this.currentSatiety = foodNeeded;
    }

    public abstract void eat();

    @Override
    public void move() {

    }

    @Override
    public void reproduce() {

    }

    public Direction chooseDirection() {
        Direction[] directions = Direction.values();
        int randomIndex = ThreadLocalRandom.current().nextInt(directions.length);
        return directions[randomIndex];
    }

    public double getWeight() {
        return weight;
    }
    public int getMaxCountPerCell() {
        return maxCountPerCell;
    }
    public int getMaxSpeed() {
        return maxSpeed;
    }

    public double getFoodNeeded() {
        return foodNeeded;
    }
    public double getCurrentSatiety() {
        return currentSatiety;
    }

    public void setCurrentSatiety(double currentSatiety) {
        this.currentSatiety = currentSatiety;
    }

}
