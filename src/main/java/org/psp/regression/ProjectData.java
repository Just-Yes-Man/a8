package org.psp.regression;

/** One historical observation: added, reused, modified LOC and development hours. */
public record ProjectData(double added, double reused, double modified, double hours) {
    public ProjectData {
        if (!Double.isFinite(added) || !Double.isFinite(reused) || !Double.isFinite(modified) || !Double.isFinite(hours))
            throw new IllegalArgumentException("Todos los valores deben ser números finitos.");
        if (added < 0 || reused < 0 || modified < 0 || hours < 0)
            throw new IllegalArgumentException("LOC y horas no pueden ser negativos.");
    }
}
