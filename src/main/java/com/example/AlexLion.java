package com.example;

import java.util.Arrays;
import java.util.List;

public class AlexLion extends Lion {

    public AlexLion(Predator predator) throws Exception {
        // Алекс всегда самец
        super("Самец", predator);
    }

    @Override
    public int getKittens() {
        return 0; // у Алекса нет львят
    }

    public List<String> getFriends() {
        return Arrays.asList("Марти", "Глория", "Мелман");
    }

    public String getPlaceOfLiving() {
        return "Нью-Йоркский зоопарк";
    }
}
