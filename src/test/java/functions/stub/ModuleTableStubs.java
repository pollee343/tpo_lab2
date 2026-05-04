package functions.stub;

import functions.MathFunction;


public final class ModuleTableStubs {

    private ModuleTableStubs() {
    }

    public static MathFunction sin(double x) {
        return TableFunctionStub.of(x, Math.sin(x));
    }

    public static MathFunction cos(double x) {
        return TableFunctionStub.of(x, Math.cos(x));
    }

    public static MathFunction tg(double x) {
        return TableFunctionStub.of(x, Math.tan(x));
    }

    public static MathFunction ctg(double x) {
        return TableFunctionStub.of(x, Math.cos(x) / Math.sin(x));
    }

    public static MathFunction sec(double x) {
        return TableFunctionStub.of(x, 1.0 / Math.cos(x));
    }

    public static MathFunction csc(double x) {
        return TableFunctionStub.of(x, 1.0 / Math.sin(x));
    }

    public static MathFunction ln(double x) {
        return TableFunctionStub.of(x, Math.log(x));
    }

    public static MathFunction log3(double x) {
        return TableFunctionStub.of(x, Math.log(x) / Math.log(3));
    }

    public static MathFunction log5(double x) {
        return TableFunctionStub.of(x, Math.log(x) / Math.log(5));
    }

    public static MathFunction log10(double x) {
        return TableFunctionStub.of(x, Math.log10(x));
    }
}
