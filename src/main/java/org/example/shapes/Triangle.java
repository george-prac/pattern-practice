package org.example.shapes;

public class Triangle implements Shape{

    private final double length;
    private final double height;

    public Triangle(double length, double height) {
        this.length = length;
        this.height = height;
    }

    @Override
    public double area() {
        return (length * height) / 2;
    }
}
