package functions.trigonometric;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CtgTest {

    private static final double EPS = 1e-6;
    private final Sin sin = new Sin(EPS);
    private final Cos cos = new Cos(sin);
    private final Ctg ctg = new Ctg(sin, cos);

    @ParameterizedTest
    @ValueSource(doubles = {
            0.3,
            -0.3,
            0.7,
            -0.7,
            1.0,
            -1.0
    })
    void cotValues(double x) {
        assertEquals(
                Math.cos(x) / Math.sin(x),
                ctg.compute(x),
                1e-5
        );
    }

    @Test
    void cotNaN() {
        assertTrue(Double.isNaN(
                ctg.compute(Double.NaN)
        ));
    }
}
