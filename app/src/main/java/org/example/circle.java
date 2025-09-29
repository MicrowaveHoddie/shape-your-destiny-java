package org.example;

public class circle extends shape {
    private double radius;

    public circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

//    @Override
//    public int numberOfSides(){
//        return 0;
//    }
}
