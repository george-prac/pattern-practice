package org.example;

public class AreaCalculator {

    private double length;
    private double height;
    private double radius;
    private final String shape;

    public AreaCalculator(String shape,
                          double length,
                          double height) {
        this.shape = shape;
        this.length = length;
        this.height = height;
    }

    public AreaCalculator(double radius) {
        this.shape = "CIRCLE";
        this.radius = radius;
    }

    public double calculateArea() {
        return switch (shape) {
            case "RECTANGLE" -> length * height;
            case "TRIANGLE" -> (length * height) / 2;
            case "CIRCLE" -> Math.PI * Math.pow(radius, 2);
            default -> 0d;
        };

    }
}
