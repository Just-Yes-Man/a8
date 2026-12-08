package org.psp.regression;

public record RegressionResult(double beta0, double beta1, double beta2, double beta3,
                               double projectedHours, double variance, double standardDeviation,
                               double tCritical, double range, double lower, double upper, int degreesOfFreedom) { }
