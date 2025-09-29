package org.example;

public class rectangle extends shape implements polygon{
    private double width;
    private double height;

    public rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double getArea() {
        return width * height;
    }

    @Override
    double getPerimeter() {
        return width + height;
    }

    @Override
    public int numberOfSides(){
        return 4;
    }

}
