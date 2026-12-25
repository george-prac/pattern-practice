package org.example.shapes;

public record Rectangle(double length,
                        double height) implements Shape {

    @Override
    public double area() {
        return height * length;
    }
}
