package functions.system;

import functions.MathFunction;
import functions.logarithmic.Ln;
import functions.logarithmic.Log;
import functions.stub.ModuleTableStubs;
import functions.trigonometric.Cos;
import functions.trigonometric.Csc;
import functions.trigonometric.Ctg;
import functions.trigonometric.Sec;
import functions.trigonometric.Sin;
import functions.trigonometric.Tg;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class SystemFunctionIntegrationTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 1e-4;

    private static final double TRIG_X = -1.0;
    private static final double LOG_X = 2.0;

    private static final MathFunction EMPTY_STUB = x -> Double.NaN;

    @Test
    void step1() {
        MathFunction sin = new Sin(EPS);

        SystemFunction function = createTrigSystem(
                sin,
                ModuleTableStubs.cos(TRIG_X),
                ModuleTableStubs.tg(TRIG_X),
                ModuleTableStubs.ctg(TRIG_X),
                ModuleTableStubs.sec(TRIG_X),
                ModuleTableStubs.csc(TRIG_X)
        );

        assertEquals(expectedTrig(TRIG_X), function.compute(TRIG_X), DELTA);
    }

    @Test
    void step2() {
        MathFunction sin = new Sin(EPS);
        MathFunction cos = new Cos(sin);

        SystemFunction function = createTrigSystem(
                sin,
                cos,
                ModuleTableStubs.tg(TRIG_X),
                ModuleTableStubs.ctg(TRIG_X),
                ModuleTableStubs.sec(TRIG_X),
                ModuleTableStubs.csc(TRIG_X)
        );

        assertEquals(expectedTrig(TRIG_X), function.compute(TRIG_X), DELTA);
    }

    @Test
    void step3() {
        MathFunction sin = new Sin(EPS);
        MathFunction cos = new Cos(sin);
        MathFunction tg = new Tg(sin, cos);

        SystemFunction function = createTrigSystem(
                sin,
                cos,
                tg,
                ModuleTableStubs.ctg(TRIG_X),
                ModuleTableStubs.sec(TRIG_X),
                ModuleTableStubs.csc(TRIG_X)
        );

        assertEquals(expectedTrig(TRIG_X), function.compute(TRIG_X), DELTA);
    }

    @Test
    void step4() {
        MathFunction sin = new Sin(EPS);
        MathFunction cos = new Cos(sin);
        MathFunction tg = new Tg(sin, cos);
        MathFunction ctg = new Ctg(sin, cos);

        SystemFunction function = createTrigSystem(
                sin,
                cos,
                tg,
                ctg,
                ModuleTableStubs.sec(TRIG_X),
                ModuleTableStubs.csc(TRIG_X)
        );

        assertEquals(expectedTrig(TRIG_X), function.compute(TRIG_X), DELTA);
    }

    @Test
    void step5() {
        MathFunction sin = new Sin(EPS);
        MathFunction cos = new Cos(sin);
        MathFunction tg = new Tg(sin, cos);
        MathFunction ctg = new Ctg(sin, cos);
        MathFunction sec = new Sec(cos);

        SystemFunction function = createTrigSystem(
                sin,
                cos,
                tg,
                ctg,
                sec,
                ModuleTableStubs.csc(TRIG_X)
        );

        assertEquals(expectedTrig(TRIG_X), function.compute(TRIG_X), DELTA);
    }

    @Test
    void step6() {
        MathFunction sin = new Sin(EPS);
        MathFunction cos = new Cos(sin);
        MathFunction tg = new Tg(sin, cos);
        MathFunction ctg = new Ctg(sin, cos);
        MathFunction sec = new Sec(cos);
        MathFunction csc = new Csc(sin);

        SystemFunction function = createTrigSystem(sin, cos, tg, ctg, sec, csc);

        assertEquals(expectedTrig(TRIG_X), function.compute(TRIG_X), DELTA);
    }

    @Test
    void step7() {
        MathFunction ln = new Ln(EPS);

        SystemFunction function = createLogSystem(
                ln,
                ModuleTableStubs.log3(LOG_X),
                ModuleTableStubs.log5(LOG_X),
                ModuleTableStubs.log10(LOG_X)
        );

        assertEquals(expectedLog(LOG_X), function.compute(LOG_X), DELTA);
    }

    @Test
    void step8() {
        MathFunction ln = new Ln(EPS);
        MathFunction log3 = new Log(ln, 3);

        SystemFunction function = createLogSystem(
                ln,
                log3,
                ModuleTableStubs.log5(LOG_X),
                ModuleTableStubs.log10(LOG_X)
        );

        assertEquals(expectedLog(LOG_X), function.compute(LOG_X), DELTA);
    }

    @Test
    void step9() {
        MathFunction ln = new Ln(EPS);
        MathFunction log3 = new Log(ln, 3);
        MathFunction log5 = new Log(ln, 5);

        SystemFunction function = createLogSystem(
                ln,
                log3,
                log5,
                ModuleTableStubs.log10(LOG_X)
        );

        assertEquals(expectedLog(LOG_X), function.compute(LOG_X), DELTA);
    }

    @Test
    void step10() {
        MathFunction ln = new Ln(EPS);
        MathFunction log3 = new Log(ln, 3);
        MathFunction log5 = new Log(ln, 5);
        MathFunction log10 = new Log(ln, 10);

        SystemFunction function = createLogSystem(ln, log3, log5, log10);

        assertEquals(expectedLog(LOG_X), function.compute(LOG_X), DELTA);
    }

    @Test
    void step11() {
        Sin sin = new Sin(EPS);
        Cos cos = new Cos(sin);
        Tg tg = new Tg(sin, cos);
        Ctg ctg = new Ctg(sin, cos);
        Sec sec = new Sec(cos);
        Csc csc = new Csc(sin);

        Ln ln = new Ln(EPS);
        Log log3 = new Log(ln, 3);
        Log log5 = new Log(ln, 5);
        Log log10 = new Log(ln, 10);

        SystemFunction function = new SystemFunction(sin, cos, tg, ctg, sec, csc, ln, log3, log5, log10);

        assertEquals(expectedLog(LOG_X), function.compute(LOG_X), DELTA);
        assertEquals(expectedTrig(TRIG_X), function.compute(TRIG_X), DELTA);
    }

    private SystemFunction createTrigSystem(
            MathFunction sin,
            MathFunction cos,
            MathFunction tg,
            MathFunction ctg,
            MathFunction sec,
            MathFunction csc
    ) {
        return new SystemFunction(
                sin, cos, tg, ctg, sec, csc,
                emptyStub(),
                emptyStub(),
                emptyStub(),
                emptyStub()
        );
    }

    private SystemFunction createLogSystem(
            MathFunction ln,
            MathFunction log3,
            MathFunction log5,
            MathFunction log10
    ) {
        return new SystemFunction(
                emptyStub(),
                emptyStub(),
                emptyStub(),
                emptyStub(),
                emptyStub(),
                emptyStub(),
                ln, log3, log5, log10
        );
    }

    private MathFunction emptyStub() {
        return EMPTY_STUB;
    }

    private double expectedTrig(double x) {
        return ((((Math.cos(x) / Math.sin(x)) * (Math.cos(x) / Math.sin(x)))
                / (Math.sin(x) * (1.0 / Math.cos(x))))
                - Math.cos(x))
                + Math.sin(x)
                - ((Math.cos(x) / (1.0 / Math.sin(x)))
                * (Math.tan(x) - Math.cos(x)));
    }

    private double expectedLog(double x) {
        double lnX = Math.log(x);
        double log3X = Math.log(x) / Math.log(3);
        double log5X = Math.log(x) / Math.log(5);
        double log10X = Math.log10(x);

        double part = ((lnX * log5X) / log10X) / (log3X * log3X);
        return (part * part) / lnX;
    }
}
