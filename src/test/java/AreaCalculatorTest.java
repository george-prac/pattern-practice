import org.example.AreaCalculator;
import org.junit.jupiter.api.Test;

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

}
