package org.psp.regression;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GaussianEliminationTest {
    @Test void solvesWithPivoting() {
        double[] x = new GaussianElimination().solve(new double[][]{{0,2},{1,1}}, new double[]{4,3});
        assertArrayEquals(new double[]{1,2}, x, 1e-12);
    }
    @Test void rejectsSingularMatrix() {
        assertThrows(IllegalArgumentException.class, () -> new GaussianElimination().solve(new double[][]{{1,2},{2,4}}, new double[]{1,2}));
    }
}
