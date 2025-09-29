package org.example;

public class rightTriangle extends shape implements polygon {
    private static double base;
    private static double height;

    public rightTriangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    @Override
    public double getPerimeter() {
        double hypotenuse = Math.sqrt(base * base + height * height);
        return base + height + hypotenuse;
    }

    @Override
    public int numberOfSides(){
        return 4;
    }

}
