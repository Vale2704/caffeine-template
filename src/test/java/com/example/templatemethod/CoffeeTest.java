package com.example.templatemethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CoffeeTest {

    @Test
    void prepareRecipe_includesAllStepsAndCondiments() {
        Coffee coffee = new Coffee();
        String result = coffee.prepareRecipe();

        assertTrue(result.contains("Hirviendo agua"));
        assertTrue(result.contains("Preparando café: filtrando el café molido"));
        assertTrue(result.contains("Servir en la taza"));
        assertTrue(result.contains("Agregando azúcar y leche"));

        int boilIdx = result.indexOf("Hirviendo agua");
        int brewIdx = result.indexOf("Preparando café: filtrando el café molido");
        int pourIdx = result.indexOf("Servir en la taza");
        int condIdx = result.indexOf("Agregando azúcar y leche");

        assertTrue(boilIdx < brewIdx && brewIdx < pourIdx && pourIdx < condIdx);
    }
}

