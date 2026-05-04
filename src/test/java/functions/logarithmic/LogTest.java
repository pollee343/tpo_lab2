package functions.logarithmic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LogTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 1e-5;

    @ParameterizedTest
    @ValueSource(doubles = {
            0.5,
            1.0,
            2.0,
            3.0,
            10.0
    })
    void log3Values(double x) {
        Ln ln = new Ln(EPS);
        Log log3 = new Log(ln, 3);

        assertEquals(
                Math.log(x) / Math.log(3),
                log3.compute(x),
                DELTA
        );
    }

    @ParameterizedTest
    @ValueSource(doubles = {
            0.5,
            1.0,
            2.0,
            5.0,
            10.0
    })
    void log5Values(double x) {
        Ln ln = new Ln(EPS);
        Log log5 = new Log(ln, 5);

        assertEquals(
                Math.log(x) / Math.log(5),
                log5.compute(x),
                DELTA
        );
    }

    @ParameterizedTest
    @ValueSource(doubles = {
            0.5,
            1.0,
            2.0,
            10.0,
            100.0
    })
    void log10Values(double x) {
        Ln ln = new Ln(EPS);
        Log log10 = new Log(ln, 10);

        assertEquals(
                Math.log10(x),
                log10.compute(x),
                DELTA
        );
    }

    @Test
    void logInvalidValues() {
        Ln ln = new Ln(EPS);
        Log log3 = new Log(ln, 3);

        assertTrue(Double.isNaN(log3.compute(0.0)));
        assertTrue(Double.isNaN(log3.compute(-1.0)));
        assertTrue(Double.isNaN(log3.compute(Double.NaN)));
    }
}