package ru.javarush.module2.island.config;

import ru.javarush.module2.island.entity.animal.predator.*;
import ru.javarush.module2.island.entity.animal.herbivore.*;
import ru.javarush.module2.island.entity.plant.Plant;


import java.util.HashMap;
import java.util.Map;

public class OrganismIcon {
    private static final Map<Class<?>, String> icons = new HashMap<>();

    static {
        icons.put(Bear.class, "\uD83D\uDC3B");
        icons.put(Boa.class, "\uD83D\uDC0D");
        icons.put(Eagle.class, "\uD83E\uDD85");
        icons.put(Fox.class, "\uD83E\uDD8A");
        icons.put(Wolf.class, "\uD83D\uDC3A");

        icons.put(Boar.class, "\uD83D\uDC17");
        icons.put(Buffalo.class, "\uD83D\uDC03");
        icons.put(Caterpillar.class, "\uD83D\uDC1B");
        icons.put(Deer.class, "\uD83E\uDD8C");
        icons.put(Duck.class, "\uD83E\uDD86");
        icons.put(Goat.class, "\uD83D\uDC10");
        icons.put(Horse.class, "\uD83D\uDC0E");
        icons.put(Mouse.class, "\uD83D\uDC2D");
        icons.put(Rabbit.class, "\uD83D\uDC07");
        icons.put(Sheep.class, "\uD83D\uDC11");

        icons.put(Plant.class, "\uD83C\uDF3F");
    }


}
