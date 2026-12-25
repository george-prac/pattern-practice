package org.example.shapes;

public record Triangle(double length,
                       double height) implements Shape {

    @Override
    public double area() {
        return (length * height) / 2;
    }
}
