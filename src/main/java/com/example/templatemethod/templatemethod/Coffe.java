package com.example.templatemethod.templatemethod;

public class Coffee extends CaffeineBeverage {

    @Override
    protected String brew() {
        return "Preparando café: filtrando el café molido";
    }

    @Override
    protected String addCondiments() {
        return "Agregando azúcar y leche";
    }

    @Override
    protected boolean customerWantsCondiments() {
        return true;
    }
}

