package functions.trigonometric;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CscTest {

    private static final double EPS = 1e-6;
    private final Sin sin = new Sin(EPS);
    private final Csc csc = new Csc(sin);

    @ParameterizedTest
    @ValueSource(doubles = {
            0.3,
            -0.3,
            0.7,
            -0.7,
            1.0,
            -1.0
    })
    void cscValues(double x) {
        assertEquals(
                1.0 / Math.sin(x),
                csc.compute(x),
                1e-5
        );
    }

    @Test
    void cscNaN() {
        assertTrue(Double.isNaN(
                csc.compute(Double.NaN)
        ));
    }
}
