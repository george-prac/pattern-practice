package org.example;

import org.example.shapes.*;

import java.util.*;
import java.util.function.Function;

public class AreaCalculator {

    private double[] dims;
    private final String shape;

    private static final Map<String, Function<double[], Shape>> shapes = registerShapes();

    public AreaCalculator(String shape,
                          double... dims) {
        this.shape = shape;
        this.dims = dims;
    }

    private static Map<String, Function<double[], Shape>> registerShapes() {
        Map<String, Function<double[], Shape>> shapes = new HashMap<>();

        shapes.put("RECTANGLE", dims -> new Rectangle(dims[0], dims[1]));
        shapes.put("TRIANGLE", dims -> new Triangle(dims[0], dims[1]));
        shapes.put("CIRCLE", dims -> new Circle(dims[0]));
        shapes.put("SQUARE", dims -> new Square(dims[0]));
        return shapes;
    }

    public double calculateArea() {
        Function<double[], Shape> factory = shapes.get(shape);
        if (factory != null) {
            return shapes.get(shape).apply(dims).area();
        }
        return 0;
    }
}
