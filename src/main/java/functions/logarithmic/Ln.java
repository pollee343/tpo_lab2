package functions.logarithmic;

import functions.MathFunction;

import java.math.BigDecimal;
import java.math.MathContext;


public class Ln implements MathFunction {

    private static final MathContext MC = MathContext.DECIMAL128;
    private static final BigDecimal TWO = BigDecimal.valueOf(2);

    private final BigDecimal epsValue;

    public Ln(double eps) {
        this.epsValue = BigDecimal.valueOf(eps);
    }

    @Override
    public double compute(double x) {
        if (Double.isNaN(x) || x <= 0) {
            return Double.NaN;
        }
        if (Double.compare(x, 1.0) == 0) {
            return 0.0;
        }

        
        BigDecimal xValue = BigDecimal.valueOf(x);
        BigDecimal y = xValue.subtract(BigDecimal.ONE, MC).divide(xValue.add(BigDecimal.ONE, MC), MC);
        BigDecimal ySquared = y.multiply(y, MC);
        BigDecimal term = y;      
        BigDecimal sum = BigDecimal.ZERO;
        int n = 1;            

        while (term.abs().compareTo(epsValue) > 0) {
            sum = sum.add(term.divide(BigDecimal.valueOf(n), MC), MC);
            term = term.multiply(ySquared, MC);    
            n += 2;           
        }

        return TWO.multiply(sum, MC).doubleValue();
    }
}
