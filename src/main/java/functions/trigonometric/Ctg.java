package functions.trigonometric;

import functions.MathFunction;


public class Ctg implements MathFunction {

    private static final double ZERO_THRESHOLD = 1e-6;

    private final MathFunction sin;
    private final MathFunction cos;

    public Ctg(MathFunction sin, MathFunction cos) {
        this.sin = sin;
        this.cos = cos;
    }

    @Override
    public double compute(double x) {
        double sinX = sin.compute(x);
        if (Double.isNaN(sinX) || Math.abs(sinX) < ZERO_THRESHOLD) {
            return Double.NaN;
        }
        return cos.compute(x) / sinX;
    }
}
