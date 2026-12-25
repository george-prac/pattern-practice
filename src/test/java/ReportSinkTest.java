import org.example.AreaReport;
import org.example.reports.AreaReportSink;
import org.example.shapes.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ReportSinkTest {

    private final List<String> results = createResultList();

    private List<String> createResultList() {
        List<String> results = new ArrayList<>();
        results.add("Shape: Rectangle, Area: 100.0");
        results.add("Shape: Rectangle, Area: 120.0");
        results.add("Shape: Square, Area: 121.0");
        results.add("Shape: Triangle, Area: 10.0");
        results.add("Shape: Circle, Area: 201.06192982974676");
        return results;
    }

    @Test
    void createRealAreaReportSink() {
        List<Shape> shapeList = new ArrayList<>();
        shapeList.add(new Rectangle(10, 10));
        shapeList.add(new Rectangle(10, 12));
        shapeList.add(new Square(11));
        shapeList.add(new Triangle(5, 4));
        shapeList.add(new Circle(8));

        AreaReport areaReport = new AreaReport(shapeList);
        AreaReportSink areaReportSink = new AreaReportSink();
        areaReport.createAreaReport(areaReportSink);
    }

    @Test
    void createFakeAreaReportSink() {
        List<Shape> shapeList = new ArrayList<>();
        shapeList.add(new Rectangle(10, 10));
        shapeList.add(new Rectangle(10, 12));
        shapeList.add(new Square(11));
        shapeList.add(new Triangle(5, 4));
        shapeList.add(new Circle(8));

        AreaReport areaReport = new AreaReport(shapeList);
        FakeReportSink areaReportSink = new FakeReportSink();
        areaReport.createAreaReport(areaReportSink);
        List<String> reportLines = areaReportSink.getReportLines();
        assertEquals(5, reportLines.size());

        IntStream.range(0, reportLines.size())
                .forEach( i -> assertTrue(reportLines.get(i).equalsIgnoreCase(results.get(i))));
    }
}
