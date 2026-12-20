package org.example;

import org.example.reports.ReportSink;
import org.example.shapes.Shape;

import java.util.List;

public class AreaReport {

    private List<Shape> shapeList;

    public AreaReport(List<Shape> shapeList) {
        this.shapeList = shapeList;
    }

    public void createAreaReport(ReportSink<Double> reportSink) {
        reportSink.reportArea(shapeList);
    }

}
