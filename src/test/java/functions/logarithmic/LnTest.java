package functions.logarithmic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LnTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 1e-5;

    @ParameterizedTest
    @ValueSource(doubles = {
            0.5,
            0.8,
            1.0,
            1.5,
            2.0,
            3.0,
            10.0
    })
    void lnValues(double x) {
        Ln ln = new Ln(EPS);

        assertEquals(
                Math.log(x),
                ln.compute(x),
                DELTA
        );
    }

    @Test
    void lnInvalidValues() {
        Ln ln = new Ln(EPS);

        assertTrue(Double.isNaN(ln.compute(0.0)));
        assertTrue(Double.isNaN(ln.compute(-1.0)));
        assertTrue(Double.isNaN(ln.compute(Double.NaN)));
    }
}