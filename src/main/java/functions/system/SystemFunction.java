package functions.system;

import functions.MathFunction;


public class SystemFunction implements MathFunction {


    private final MathFunction sin;
    private final MathFunction cos;
    private final MathFunction tg;
    private final MathFunction ctg;
    private final MathFunction sec;
    private final MathFunction csc;

    private final MathFunction ln;
    private final MathFunction log3;
    private final MathFunction log5;
    private final MathFunction log10;

    public SystemFunction(
            MathFunction sin,
            MathFunction cos,
            MathFunction tg,
            MathFunction ctg,
            MathFunction sec,
            MathFunction csc,
            MathFunction ln,
            MathFunction log3,
            MathFunction log5,
            MathFunction log10
    ) {
        this.sin = sin;
        this.cos = cos;
        this.tg = tg;
        this.ctg = ctg;
        this.sec = sec;
        this.csc = csc;
        this.ln = ln;
        this.log3 = log3;
        this.log5 = log5;
        this.log10 = log10;
    }

    @Override
    public double compute(double x) {
        if (Double.isNaN(x)) {
            return Double.NaN;
        }

        if (x <= 0) {
            
            double sinX  = sin.compute(x);
            double cosX  = cos.compute(x);
            double tgX   = tg.compute(x);
            double ctgX  = ctg.compute(x);
            double secX  = sec.compute(x);
            double cscX  = csc.compute(x);

            return ((((ctgX * ctgX) / (sinX * secX)) - cosX) + sinX)
                    - ((cosX / cscX) * (tgX - cosX));
        }

        
        double lnX    = ln.compute(x);
        double log3X  = log3.compute(x);
        double log5X  = log5.compute(x);
        double log10X = log10.compute(x);

        
        double part = ((lnX * log5X) / log10X) / (log3X * log3X);

        
        return (part * part) / lnX;
    }


}
