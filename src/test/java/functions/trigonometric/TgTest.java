package functions.trigonometric;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class TgTest {

    private static final double EPS = 1e-6;
    private final Sin sin = new Sin(EPS);
    private final Cos cos = new Cos(sin);
    private final Tg tg = new Tg(sin, cos);

    @ParameterizedTest
    @ValueSource(doubles = {
            0.0,
            0.3,
            -0.3,
            0.7,
            -0.7,
            1.0
    })
    void tanValues(double x) {
        assertEquals(
                Math.tan(x),
                tg.compute(x),
                1e-5
        );
    }

    @Test
    void tanNaN() {
        assertTrue(Double.isNaN(
                tg.compute(Double.NaN)
        ));
    }
}
