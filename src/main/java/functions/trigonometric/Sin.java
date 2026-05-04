package functions.trigonometric;

import functions.MathFunction;

import java.math.BigDecimal;
import java.math.MathContext;


public class Sin implements MathFunction {

    private final BigDecimal epsValue;
    private final double processThreshold;

    public Sin(double eps) {
        this.epsValue = BigDecimal.valueOf(eps);
        this.processThreshold = Math.max(eps * 100, 1e-12);
    }

    @Override
    public double compute(double x) {
        if (Double.isNaN(x)) {
            return Double.NaN;
        }

        x = normalizeAngle(x);

        Double snappedValue = processSpecialValue(x);
        if (snappedValue != null) {
            return snappedValue;
        }

        BigDecimal xValue = BigDecimal.valueOf(x);
        BigDecimal sum = calculateSinBySeries(xValue);

        return sum.doubleValue();
    }

    private BigDecimal calculateSinBySeries(BigDecimal xValue) {
        BigDecimal xSquared = xValue.multiply(xValue, MathContext.DECIMAL128);


        BigDecimal term = xValue;
        BigDecimal sum = xValue;
        int n = 1;


        while (term.abs().compareTo(epsValue) > 0) {

            BigDecimal divisor = BigDecimal.valueOf((long) (2L * n) * (2L * n + 1));
            term = term.multiply(xSquared.negate(), MathContext.DECIMAL128).divide(divisor, MathContext.DECIMAL128);
            sum = sum.add(term, MathContext.DECIMAL128);
            n++;
        }
        return sum;
    }

    private double normalizeAngle(double x) {
        double normalized = x % (2 * Math.PI);

        if (normalized > Math.PI) {
            normalized -= 2 * Math.PI;
        } else if (normalized < -Math.PI) {
            normalized += 2 * Math.PI;
        }

        return normalized;
    }

    private Double processSpecialValue(double x) {
        if (Math.abs(x) < processThreshold) {
            return 0.0;
        }
        if (Math.abs(x - Math.PI) < processThreshold || Math.abs(x + Math.PI) < processThreshold) {
            return 0.0;
        }
        if (Math.abs(x - Math.PI / 2.0) < processThreshold) {
            return 1.0;
        }
        if (Math.abs(x + Math.PI / 2.0) < processThreshold) {
            return -1.0;
        }
        return null;
    }
}
