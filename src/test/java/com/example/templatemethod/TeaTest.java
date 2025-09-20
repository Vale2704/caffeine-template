package com.example.templatemethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TeaTest {

    @Test
    void prepareRecipe_whenHookReturnsFalse_skipsCondiments() {
        Tea tea = new Tea();
        String result = tea.prepareRecipe();

        assertTrue(result.contains("Hirviendo agua"));
        assertTrue(result.contains("Preparando té: dejando las hojas en infusión"));
        assertTrue(result.contains("Servir en la taza"));

        assertFalse(result.contains("Agregando limón"));
        assertTrue(result.contains("No condiments"));

        int boilIdx = result.indexOf("Hirviendo agua");
        int brewIdx = result.indexOf("Preparando té: dejando las hojas en infusión");
        int pourIdx = result.indexOf("Servir en la taza");

        assertTrue(boilIdx < brewIdx && brewIdx < pourIdx);
    }
}

