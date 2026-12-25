package org.example.shapes;

public record Square(double length) implements Shape {

    @Override
    public double area() {
        return Math.pow(length, 2);
    }
}
