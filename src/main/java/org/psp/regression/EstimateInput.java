package org.psp.regression;

/** Predictor values for the project to estimate. */
public record EstimateInput(double added, double reused, double modified) {
    public EstimateInput {
        if (!Double.isFinite(added) || !Double.isFinite(reused) || !Double.isFinite(modified))
            throw new IllegalArgumentException("Los valores de entrada deben ser números finitos.");
        if (added < 0 || reused < 0 || modified < 0)
            throw new IllegalArgumentException("LOC no puede ser negativo.");
    }
}
