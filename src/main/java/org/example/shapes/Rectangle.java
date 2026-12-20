package org.example.shapes;

public class Rectangle implements Shape {

    private final double length;
    private final double height;

    public Rectangle(double length,
                     double height) {
        this.length = length;
        this.height = height;
    }

    @Override
    public double area() {
        return height * length;
    }

    @Override
    public String toString() {
        return null;
    }
}
