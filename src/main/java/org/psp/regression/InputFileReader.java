package org.psp.regression;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Reads comma, semicolon, tab, or whitespace separated numeric rows. */
public final class InputFileReader {
    public InputData read(Path path) throws IOException {
        if (path == null || !Files.isRegularFile(path)) throw new IllegalArgumentException("Seleccione un archivo existente.");
        if (!path.getFileName().toString().toLowerCase().endsWith(".txt")) throw new IllegalArgumentException("El archivo debe tener extensión .txt.");
        List<ProjectData> history = new ArrayList<>();
        EstimateInput estimate = null;
        List<String> errors = new ArrayList<>();
        List<String> lines = Files.readAllLines(path);
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).split("#", 2)[0].trim();
            if (line.isEmpty()) continue;
            String[] fields = line.split("[,;\\s]+", -1);
            try {
                if (fields.length == 4) {
                    double[] v = parse(fields);
                    history.add(new ProjectData(v[0], v[1], v[2], v[3]));
                } else if (fields.length == 3 && estimate == null) {
                    double[] v = parse(fields);
                    estimate = new EstimateInput(v[0], v[1], v[2]);
                } else {
                    errors.add("Línea " + (i + 1) + ": se esperaban 4 valores históricos o 3 valores de estimación.");
                }
            } catch (IllegalArgumentException ex) {
                errors.add("Línea " + (i + 1) + ": " + ex.getMessage());
            }
        }
        if (history.size() < 5) errors.add("Se requieren al menos 5 filas históricas (n > 4).");
        if (estimate == null) errors.add("Falta una fila de estimación con 3 valores.");
        if (!errors.isEmpty()) throw new IllegalArgumentException(String.join("\n", errors));
        return new InputData(history, estimate);
    }

    private double[] parse(String[] fields) {
        double[] values = new double[fields.length];
        for (int i = 0; i < fields.length; i++) values[i] = Double.parseDouble(fields[i]);
        return values;
    }
}
