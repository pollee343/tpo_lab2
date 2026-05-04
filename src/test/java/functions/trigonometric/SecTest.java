package functions.trigonometric;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SecTest {

    private static final double EPS = 1e-6;
    private final Sin sin = new Sin(EPS);
    private final Cos cos = new Cos(sin);
    private final Sec sec = new Sec(cos);

    @ParameterizedTest
    @ValueSource(doubles = {
            0.0,
            0.3,
            -0.3,
            1.0,
            -1.0
    })
    void secValues(double x) {
        assertEquals(
                1.0 / Math.cos(x),
                sec.compute(x),
                1e-5
        );
    }

    @Test
    void secNaN() {
        assertTrue(Double.isNaN(
                sec.compute(Double.NaN)
        ));
    }
}
