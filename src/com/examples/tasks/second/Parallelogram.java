package com.examples.tasks.second;

public abstract class Parallelogram implements Figure {
    private final double sideA;
    private final double sideB;

    Parallelogram(double sideA, double sideB){
        this.sideA = sideA;
        this.sideB = sideB;
    }

    @Override
    public double getArea(){
        return this.sideA * sideB;
    }
}
