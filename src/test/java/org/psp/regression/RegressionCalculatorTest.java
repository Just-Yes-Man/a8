package org.psp.regression;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RegressionCalculatorTest {
    private final RegressionCalculator calculator = new RegressionCalculator();
    @Test void reproducesProgram8Table1() {
        var r = calculator.calculate(List.of(new ProjectData(345,65,23,31.4),new ProjectData(168,18,18,14.6),
                new ProjectData(94,0,0,6.4),new ProjectData(187,185,98,28.3),new ProjectData(621,87,10,42.1),new ProjectData(255,0,0,15.3)), new EstimateInput(185,150,45));
        assertEquals(0.56645, r.beta0(), 0.00002); assertEquals(0.06533, r.beta1(), 0.00002);
        assertEquals(0.008719, r.beta2(), 0.000002); assertEquals(0.15105, r.beta3(), 0.00002);
        assertEquals(20.76, r.projectedHours(), 0.02); assertEquals(26.89, r.upper(), 0.03); assertEquals(14.63, r.lower(), 0.03);
    }
    @Test void reproducesProgram8Table3() {
        var r = calculator.calculate(List.of(new ProjectData(1142,1060,325,201),new ProjectData(863,995,98,98),new ProjectData(1065,3205,23,162),
                new ProjectData(554,120,0,54),new ProjectData(983,2896,120,138),new ProjectData(256,485,88,61)), new EstimateInput(650,3000,155));
        assertEquals(6.7013, r.beta0(), 0.002); assertEquals(0.0784, r.beta1(), 0.0002);
        assertEquals(0.0150, r.beta2(), 0.0002); assertEquals(0.2461, r.beta3(), 0.0002);
        assertEquals(140.9, r.projectedHours(), 0.1); assertEquals(179.7, r.upper(), 0.2); assertEquals(102.1, r.lower(), 0.2);
    }
    @Test void rejectsTooFewRowsAndDegeneratePredictors() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(List.of(), new EstimateInput(1,1,1)));
        var same = List.of(new ProjectData(1,1,1,1),new ProjectData(1,1,1,2),new ProjectData(1,1,1,3),new ProjectData(1,1,1,4),new ProjectData(1,1,1,5));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(same, new EstimateInput(1,1,1)));
    }
}
