package org.example.reports;

import org.example.shapes.Shape;

import java.util.List;
import java.util.Map;

public interface ReportSink<E> {

    void reportArea(Map<String, E> report);
    void reportArea(List<Shape> shapeList);
}
