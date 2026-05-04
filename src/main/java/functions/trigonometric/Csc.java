package functions.trigonometric;

import functions.MathFunction;


public class Csc implements MathFunction {

    private static final double ZERO_THRESHOLD = 1e-6;

    private final MathFunction sin;

    public Csc(MathFunction sin) {
        this.sin = sin;
    }

    @Override
    public double compute(double x) {
        double sinX = sin.compute(x);
        if (Double.isNaN(sinX) || Math.abs(sinX) < ZERO_THRESHOLD) {
            return Double.NaN;
        }
        return 1 / sinX;
    }
}
