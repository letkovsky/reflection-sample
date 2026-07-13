package com.company;

public class Calculator {


    @SUM
    public double sum(double a, double b){
        return a + b;
    }

    @SUB
    public double sub(double a, double b){
        return a - b;
    }

    @MUL
    public double mul(double a, double b){
        return a * b;
    }

    @DIV
    public double div(double a, double b){
        return a / b;
    }
}
