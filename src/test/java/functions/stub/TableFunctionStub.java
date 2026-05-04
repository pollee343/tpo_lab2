package functions.stub;

import functions.MathFunction;

import java.util.Map;


public class TableFunctionStub implements MathFunction {

    private static final double EPS = 1e-9;

    private final Map<Double, Double> values;

    public TableFunctionStub(Map<Double, Double> values) {
        this.values = values;
    }

    public static TableFunctionStub of(double x, double value) {
        return new TableFunctionStub(Map.of(x, value));
    }

    @Override
    public double compute(double x) {
        for (Map.Entry<Double, Double> entry : values.entrySet()) {
            if (Math.abs(entry.getKey() - x) <= EPS) {
                return entry.getValue();
            }
        }
        return Double.NaN;
    }
}
