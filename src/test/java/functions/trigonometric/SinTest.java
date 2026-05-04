package functions.trigonometric;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SinTest {

    private static final double EPS = 1e-6;
    private final Sin sin = new Sin(EPS);

    @ParameterizedTest
    @ValueSource(doubles = {
            0.0,
            0.5,
            -0.5,
            1.0,
            -1.0,
            Math.PI / 6,
            -Math.PI / 4,
            Math.PI / 2
    })
    void sinValues(double x) {
        assertEquals(
                Math.sin(x),
                sin.compute(x),
                1e-6
        );
    }

    @Test
    void sinNaN() {
        assertTrue(Double.isNaN(
                sin.compute(Double.NaN)
        ));
    }
}