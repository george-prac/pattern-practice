import org.example.AreaCalculator;
import org.example.AreaReport;
import org.example.reports.AreaReportSink;
import org.example.reports.FakeReportSink;
import org.example.shapes.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AreaCalculatorTest {

    @Test
    void getAreaOfRectangle() {
        AreaCalculator areaCalculator = new AreaCalculator("RECTANGLE", 10, 10);
        assertEquals(100.0, areaCalculator.calculateArea(), 0.0);
    }

    @Test
    void getAreaOfTriangle() {
        AreaCalculator areaCalculator = new AreaCalculator("TRIANGLE", 10, 10);
        assertEquals(50.0, areaCalculator.calculateArea(), 0.0);
    }

    @Test
    void getAreaOfCircle() {
        AreaCalculator areaCalculator = new AreaCalculator("CIRCLE", 10);
        assertEquals(100.0 * Math.PI, areaCalculator.calculateArea(), 0.0);
    }

    @Test
    void getAreaOfSquare() {
        AreaCalculator areaCalculator = new AreaCalculator("SQUARE", 5);
        assertEquals(25d, areaCalculator.calculateArea(), 0.0);
    }

    @Test
    void createRealAreaReportSink() {
        List<Shape> shapeList = new ArrayList<>();
        shapeList.add(new Rectangle(10, 10));
        shapeList.add(new Square(11));
        shapeList.add(new Triangle(5, 4));
        shapeList.add(new Circle(8));

        AreaReport areaReport = new AreaReport(shapeList);
        AreaReportSink areaReportSink = new AreaReportSink();
        areaReport.createAreaReport(areaReportSink);
        assertEquals(4, areaReportSink.getReport().size());
    }

    @Test
    void createFakeAreaReportSink() {
        List<Shape> shapeList = new ArrayList<>();
        shapeList.add(new Rectangle(10, 10));
        shapeList.add(new Square(11));
        shapeList.add(new Triangle(5, 4));
        shapeList.add(new Circle(8));

        AreaReport areaReport = new AreaReport(shapeList);
        FakeReportSink areaReportSink = new FakeReportSink();
        areaReport.createAreaReport(areaReportSink);
        assertEquals(4, areaReportSink.getReport().size());
    }

}
