package org.example;

import org.example.reports.ReportSink;
import org.example.shapes.Shape;

import java.util.List;
import java.util.stream.Collectors;

public class AreaReport {

    private final List<Shape> shapeList;

    public AreaReport(List<Shape> shapeList) {
        this.shapeList = shapeList;
    }

    private String createReport() {
        return shapeList.stream()
                .map(this::addRecordToReport)
                .collect(Collectors.joining());
    }

    private String addRecordToReport(Shape shape) {
        return "".concat("Shape: ")
                .concat(shape.getClass().getSimpleName())
                .concat(", Area: ")
                .concat(String.valueOf(shape.area()))
                .concat("\n");
    }

    public void createAreaReport(ReportSink reportSink) {
        String report = createReport();
        reportSink.report(report);
    }

}
