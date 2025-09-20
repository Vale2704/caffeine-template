package com.example.templatemethod.templatemethod;

public abstract class CaffeineBeverage {

    public final String prepareRecipe() {
        StringBuilder sb = new StringBuilder();
        sb.append(boilWater()).append("\n");
        sb.append(brew()).append("\n");
        sb.append(pourInCup()).append("\n");
        if (customerWantsCondiments()) {
            sb.append(addCondiments()).append("\n");
        } else {
            sb.append("No condiments\n");
        }
        return sb.toString().trim();
    }

    protected String boilWater() {
        return "Hirviendo agua";
    }

    protected String pourInCup() {
        return "Servir en la taza";
    }

    protected abstract String brew();
    protected abstract String addCondiments();

    // Hook
    protected boolean customerWantsCondiments() {
        return true;
    }
}

