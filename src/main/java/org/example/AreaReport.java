package org.example;

import org.example.reports.ReportSink;
import org.example.shapes.Shape;

import java.util.List;

public class AreaReport {

    private final List<Shape> shapeList;
    private String report = "";

    public AreaReport(List<Shape> shapeList) {
        this.shapeList = shapeList;
    }

    private void createReport() {
        shapeList.forEach(this::addRecordToReport);
    }

    private void addRecordToReport(Shape shape) {
        this.report = this.report.concat("Shape: ")
                .concat(shape.getClass().getCanonicalName())
                .concat("Area: ")
                .concat(String.valueOf(shape.area()))
                .concat("\n");
    }

    public void createAreaReport(ReportSink reportSink) {
        createReport();
        reportSink.report(report);
    }

}
