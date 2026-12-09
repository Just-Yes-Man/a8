package org.psp.regression;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.GraphicsEnvironment;
import java.awt.AWTError;
import java.io.IOException;
import java.nio.file.Path;

public final class Main {
    private Main() { }
    public static void main(String[] args) throws IOException {
        if (args.length > 1) throw new IllegalArgumentException("Uso: Main [archivo.txt]");
        if (args.length == 1) {
            runCommandLine(Path.of(args[0]));
            return;
        }
        if (GraphicsEnvironment.isHeadless()) {
            System.err.println("Se requiere un entorno gráfico para abrir el selector de archivos.");
            return;
        }
        try {
        SwingUtilities.invokeLater(() -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Seleccione los datos de regresión PSP 2.1");
            chooser.setFileFilter(new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt"));
            if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) return;
            try {
                InputData input = new InputFileReader().read(Path.of(chooser.getSelectedFile().toURI()));
                RegressionResult r = new RegressionCalculator().calculate(input.historical(), input.estimate());
                JOptionPane.showMessageDialog(null, formatResult(r), "Resultado PSP 2.1", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "No se pudo procesar el archivo", JOptionPane.ERROR_MESSAGE);
            }
        });
        } catch (AWTError error) {
            System.err.println("No se pudo iniciar la interfaz gráfica. Compruebe que haya una sesión de escritorio activa.");
        }
    }

    private static void runCommandLine(Path path) throws IOException {
        InputData input = new InputFileReader().read(path);
        RegressionResult result = new RegressionCalculator().calculate(input.historical(), input.estimate());
        System.out.println(formatResult(result));
    }

    private static String formatResult(RegressionResult r) {
        return String.format(java.util.Locale.US,
                "Regresión lineal múltiple (PSP 2.1)\n\nβ0 = %.6f\nβ1 = %.8f\nβ2 = %.8f\nβ3 = %.8f\n\nHoras proyectadas = %.4f\nIntervalo de predicción 70%% = [%.4f, %.4f]\nRango = %.4f\nGrados de libertad = %d",
                r.beta0(), r.beta1(), r.beta2(), r.beta3(), r.projectedHours(), r.lower(), r.upper(), r.range(), r.degreesOfFreedom());
    }
}
