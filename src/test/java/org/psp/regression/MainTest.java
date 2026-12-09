package org.psp.regression;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {
    @Test
    void printsRegressionResultsInCommandLineMode() throws Exception {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream capturedOut = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capturedOut);
            Main.main(new String[]{Path.of("datos", "tabla-1.txt").toString()});
            Main.main(new String[]{Path.of("datos", "tabla-3.txt").toString()});
        } finally {
            System.setOut(originalOut);
        }

        String result = output.toString(StandardCharsets.UTF_8);
        assertEquals(2, result.split("Regresión lineal múltiple \\(PSP 2\\.1\\)", -1).length - 1);
        assertTrue(result.contains("Horas proyectadas ="));
        assertTrue(result.contains("Intervalo de predicción 70% ="));
    }
}
