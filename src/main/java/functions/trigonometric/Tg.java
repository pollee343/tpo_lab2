package functions.trigonometric;

import functions.MathFunction;


public class Tg implements MathFunction {

    private static final double ZERO_THRESHOLD = 1e-6;

    private final MathFunction sin;
    private final MathFunction cos;

    public Tg(MathFunction sin, MathFunction cos) {
        this.sin = sin;
        this.cos = cos;
    }

    @Override
    public double compute(double x) {
        double cosX = cos.compute(x);
        if (Double.isNaN(cosX) || Math.abs(cosX) < ZERO_THRESHOLD) {
            return Double.NaN;
        }
        return sin.compute(x) / cosX;
    }
}
