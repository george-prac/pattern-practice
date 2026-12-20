package org.example.reports;

import org.example.shapes.Shape;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AreaReportSink implements ReportSink<Double> {

    private Map<String, Double> report = new HashMap<>();

    @Override
    public void reportArea(Map<String, Double> report) {
        report.forEach(this::printShapeArea);
    }

    @Override
    public void reportArea(List<Shape> shapeList) {
        shapeList.forEach(shape -> this.createReport(shape.getClass().getName().toUpperCase(), shape.area()));
        this.reportArea(report);
    }

    public Map<String, Double> getReport() {
        return report;
    }

    private void createReport(String shape,
                              double area) {
        report.put(shape, area);
    }

    private void printShapeArea(String shape,
                                Double area) {
        System.out.println("Shape: " + shape + ", Area: " + area.toString());
    }
}
