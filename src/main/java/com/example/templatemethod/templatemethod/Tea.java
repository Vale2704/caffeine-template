package com.example.templatemethod.templatemethod;

public class Tea extends CaffeineBeverage {

    @Override
    protected String brew() {
        return "Preparando té: dejando las hojas en infusión";
    }

    @Override
    protected String addCondiments() {
        return "Agregando limón";
    }

    @Override
    protected boolean customerWantsCondiments() {
        return false;
    }
}


