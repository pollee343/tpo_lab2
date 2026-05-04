package functions.system;

import functions.logarithmic.Ln;
import functions.logarithmic.Log;
import functions.trigonometric.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class SystemFunctionTest {

    private static final double EPS   = 1e-6;
    private static final double DELTA = 1e-4;

    private final SystemFunction function = createFunction();

    private static SystemFunction createFunction() {
        Sin sin  = new Sin(EPS);
        Cos cos  = new Cos(sin);
        Tg  tan  = new Tg(sin, cos);
        Ctg cot  = new Ctg(sin, cos);
        Sec sec  = new Sec(cos);
        Csc csc  = new Csc(sin);

        Ln  ln    = new Ln(EPS);
        Log log3  = new Log(ln, 3);
        Log log5  = new Log(ln, 5);
        Log log10 = new Log(ln, 10);

        return new SystemFunction(sin, cos, tan, cot, sec, csc, ln, log3, log5, log10);
    }

    
    @ParameterizedTest
    @ValueSource(doubles = { -1.0, -0.7, -2.0 })
    void systemTrigBranchValues(double x) {
        SystemFunction function = createFunction();

        
        double expected =
                ((((Math.cos(x) / Math.sin(x)) * (Math.cos(x) / Math.sin(x)))
                        / (Math.sin(x) * (1.0 / Math.cos(x))))
                        - Math.cos(x))
                        + Math.sin(x)
                        - ((Math.cos(x) / (1.0 / Math.sin(x)))
                        * (Math.tan(x) - Math.cos(x)));

        assertEquals(expected, function.compute(x), DELTA);
    }

    
    @ParameterizedTest
    @ValueSource(doubles = {2.0, 3.0, 10.0 })
    void systemLogBranchValues(double x) {
        SystemFunction function = createFunction();

        double lnX    = Math.log(x);
        double log3X  = Math.log(x) / Math.log(3);
        double log5X  = Math.log(x) / Math.log(5);
        double log10X = Math.log10(x);

        double part    = ((lnX * log5X) / log10X) / (log3X * log3X);
        double expected = (part * part) / lnX;

        assertEquals(expected, function.compute(x), DELTA);
    }

    
    @Test
    void systemNaN() {
        SystemFunction function = createFunction();
        assertTrue(Double.isNaN(function.compute(Double.NaN)));
    }

    
    @Test
    void systemTrigUndefinedAtZero() {
        SystemFunction function = createFunction();
        double result = function.compute(0.0);
        assertTrue(Double.isNaN(result) || Double.isInfinite(result));
    }

    
    @Test
    void systemLogUndefinedAtOne() {
        SystemFunction function = createFunction();
        double result = function.compute(1.0);
        assertTrue(Double.isNaN(result) || Double.isInfinite(result));
    }
}
