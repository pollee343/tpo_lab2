package functions.trigonometric;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CosTest {

    private static final double EPS = 1e-6;
    private final Sin sin = new Sin(EPS);
    private final Cos cos = new Cos(sin);

    @ParameterizedTest
    @ValueSource(doubles = {
            0.0,
            0.5,
            -0.5,
            1.0,
            -1.0,
            Math.PI / 3,
            -Math.PI / 4,
            Math.PI
    })
    void cosValues(double x) {
        assertEquals(
                Math.cos(x),
                cos.compute(x),
                1e-6
        );
    }

    @Test
    void cosNaN() {
        assertTrue(Double.isNaN(
                cos.compute(Double.NaN)
        ));
    }
}
