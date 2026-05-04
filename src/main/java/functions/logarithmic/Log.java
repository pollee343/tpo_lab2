package functions.logarithmic;

import functions.MathFunction;


public class Log implements MathFunction {

    private final MathFunction ln;
    private final double base;

    public Log(MathFunction ln, double base) {
        this.ln = ln;
        this.base = base;
    }

    @Override
    public double compute(double x) {
        if (Double.isNaN(x) || x <= 0 || Double.isNaN(base) || base <= 0 || base == 1.0) {
            return Double.NaN;
        }

        double lnX = ln.compute(x);
        double lnBase = ln.compute(base);

        if (Double.isNaN(lnX) || Double.isNaN(lnBase) || lnBase == 0.0) {
            return Double.NaN;
        }

        return lnX / lnBase;
    }
}
