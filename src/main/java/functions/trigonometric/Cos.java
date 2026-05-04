package functions.trigonometric;

import functions.MathFunction;


public class Cos implements MathFunction {

    private final MathFunction sin;

    public Cos(MathFunction sin) {
        this.sin = sin;
    }

    @Override
    public double compute(double x) {
        if (Double.isNaN(x)) {
            return Double.NaN;
        }
        return sin.compute(x + Math.PI / 2.0);
    }
}
