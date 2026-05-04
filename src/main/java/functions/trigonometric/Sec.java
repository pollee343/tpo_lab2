package functions.trigonometric;

import functions.MathFunction;


public class Sec implements MathFunction {

    private static final double ZERO_THRESHOLD = 1e-6;

    private final MathFunction cos;

    public Sec(MathFunction cos) {
        this.cos = cos;
    }

    @Override
    public double compute(double x) {
        double cosX = cos.compute(x);
        if (Double.isNaN(cosX) || Math.abs(cosX) < ZERO_THRESHOLD) {
            return Double.NaN;
        }
        return 1 / cosX;
    }
}
