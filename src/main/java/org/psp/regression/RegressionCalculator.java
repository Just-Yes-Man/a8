package org.psp.regression;

import org.apache.commons.math3.distribution.TDistribution;
import java.util.List;

/** Computes PSP Program 8 three-variable least-squares regression and 70% PI. */
public final class RegressionCalculator {
    private final GaussianElimination solver;
    public RegressionCalculator() { this(new GaussianElimination()); }
    RegressionCalculator(GaussianElimination solver) { this.solver = solver; }

    public RegressionResult calculate(List<ProjectData> data, EstimateInput estimate) {
        if (data == null || data.size() < 5) throw new IllegalArgumentException("Se requieren al menos 5 observaciones históricas.");
        int n = data.size();
        double[][] normal = new double[4][4];
        double[] rhs = new double[4];
        for (ProjectData p : data) {
            double[] x = {1, p.added(), p.reused(), p.modified()};
            for (int r = 0; r < 4; r++) {
                rhs[r] += x[r] * p.hours();
                for (int c = 0; c < 4; c++) normal[r][c] += x[r] * x[c];
            }
        }
        double[] b = solver.solve(normal, rhs);
        double projected = b[0] + b[1] * estimate.added() + b[2] * estimate.reused() + b[3] * estimate.modified();
        double meanA = data.stream().mapToDouble(ProjectData::added).average().orElseThrow();
        double meanR = data.stream().mapToDouble(ProjectData::reused).average().orElseThrow();
        double meanM = data.stream().mapToDouble(ProjectData::modified).average().orElseThrow();
        double ssA = data.stream().mapToDouble(p -> sq(p.added() - meanA)).sum();
        double ssR = data.stream().mapToDouble(p -> sq(p.reused() - meanR)).sum();
        double ssM = data.stream().mapToDouble(p -> sq(p.modified() - meanM)).sum();
        if (ssA == 0 || ssR == 0 || ssM == 0) throw new IllegalArgumentException("Cada variable histórica debe tener variación para calcular el intervalo.");
        double sse = data.stream().mapToDouble(p -> sq(p.hours() - (b[0] + b[1]*p.added() + b[2]*p.reused() + b[3]*p.modified()))).sum();
        int dof = n - 4;
        double variance = sse / dof;
        double sigma = Math.sqrt(variance);
        double leverage = 1 + 1.0/n + sq(estimate.added()-meanA)/ssA + sq(estimate.reused()-meanR)/ssR + sq(estimate.modified()-meanM)/ssM;
        double t = new TDistribution(dof).inverseCumulativeProbability(0.85);
        double range = t * sigma * Math.sqrt(leverage);
        return new RegressionResult(b[0], b[1], b[2], b[3], projected, variance, sigma, t, range, projected-range, projected+range, dof);
    }
    private static double sq(double x) { return x*x; }
}
