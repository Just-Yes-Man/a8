package org.psp.regression;

/** Partial-pivoting Gaussian elimination with back substitution. */
public final class GaussianElimination {
    private static final double EPSILON = 1e-12;

    public double[] solve(double[][] coefficients, double[] rightHandSide) {
        int n = rightHandSide.length;
        if (n == 0 || coefficients.length != n) throw new IllegalArgumentException("La matriz debe ser cuadrada y no vacía.");
        double[][] a = new double[n][n + 1];
        for (int r = 0; r < n; r++) {
            if (coefficients[r] == null || coefficients[r].length != n) throw new IllegalArgumentException("La matriz debe ser cuadrada.");
            System.arraycopy(coefficients[r], 0, a[r], 0, n);
            a[r][n] = rightHandSide[r];
        }
        for (int col = 0; col < n; col++) {
            int pivot = col;
            for (int r = col + 1; r < n; r++) if (Math.abs(a[r][col]) > Math.abs(a[pivot][col])) pivot = r;
            if (Math.abs(a[pivot][col]) < EPSILON) throw new IllegalArgumentException("Los datos producen una matriz singular; no se puede calcular la regresión.");
            double[] tmp = a[col]; a[col] = a[pivot]; a[pivot] = tmp;
            double divisor = a[col][col];
            for (int c = col; c <= n; c++) a[col][c] /= divisor;
            for (int r = col + 1; r < n; r++) {
                double factor = a[r][col];
                for (int c = col; c <= n; c++) a[r][c] -= factor * a[col][c];
            }
        }
        double[] solution = new double[n];
        for (int r = n - 1; r >= 0; r--) {
            solution[r] = a[r][n];
            for (int c = r + 1; c < n; c++) solution[r] -= a[r][c] * solution[c];
        }
        return solution;
    }
}
