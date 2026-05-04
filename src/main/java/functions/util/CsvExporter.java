package functions.util;

import functions.MathFunction;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class CsvExporter {

    private static final String DEFAULT_DELIMITER = ",";

    
    public static void export(MathFunction f, double from, double to, double step, String file) {
        export(f, from, to, step, DEFAULT_DELIMITER, file);
    }

    
    public static void export(MathFunction f, double from, double to, double step, String delimiter, String file) {
        validateArguments(f, step, delimiter, file);
        Path path = Path.of(file).toAbsolutePath();
        createParentDirectories(path);

        try (FileWriter writer = new FileWriter(path.toFile())) {
            writer.write("x" + delimiter + "result(x)\n");

            for (double x = from; x <= to; x += step) {
                writer.write(x + delimiter + f.compute(x) + "\n");
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to export CSV to " + path, e);
        }
    }

    private static void validateArguments(MathFunction f, double step, String delimiter, String file) {
        if (f == null) {
            throw new IllegalArgumentException("Function must not be null");
        }
        if (step <= 0) {
            throw new IllegalArgumentException("Step must be positive");
        }
        if (delimiter == null || delimiter.isEmpty()) {
            throw new IllegalArgumentException("Delimiter must not be empty");
        }
        if (file == null || file.isBlank()) {
            throw new IllegalArgumentException("File path must not be blank");
        }
    }

    private static void createParentDirectories(Path path) {
        Path parent = path.getParent();
        if (parent == null) {
            return;
        }

        try {
            Files.createDirectories(parent);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to create directories for " + path, e);
        }
    }
}
