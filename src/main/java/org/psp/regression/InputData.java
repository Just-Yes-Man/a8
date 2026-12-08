package org.psp.regression;

import java.util.List;

public record InputData(List<ProjectData> historical, EstimateInput estimate) {
    public InputData {
        historical = List.copyOf(historical);
        if (estimate == null) throw new IllegalArgumentException("Faltan los datos del proyecto a estimar.");
    }
}
