package com.example.templatemethod.templatemethod;

public class Demo {
    public static void main(String[] args) {
        CaffeineBeverage coffee = new Coffee();
        System.out.println("--- Preparando Coffee ---");
        System.out.println(coffee.prepareRecipe());

        System.out.println();

        CaffeineBeverage tea = new Tea();
        System.out.println("--- Preparando Tea ---");
        System.out.println(tea.prepareRecipe());
    }
}
