
import functions.MathFunction;
import functions.logarithmic.Ln;
import functions.logarithmic.Log;
import functions.system.SystemFunction;
import functions.trigonometric.*;
import functions.util.CsvExporter;

import java.nio.file.Path;

public class Main {

    private static final String REPORTS_DIR = "reports";

    public static void main(String[] args) {

        double EPS = 1e-10;

        Sin sin  = new Sin(EPS);
        Cos cos  = new Cos(sin);
        Tg  tg   = new Tg(sin, cos);
        Ctg ctg  = new Ctg(sin, cos);
        Sec sec  = new Sec(cos);
        Csc csc  = new Csc(sin);

        Ln  ln    = new Ln(EPS);
        Log log3  = new Log(ln, 3);
        Log log5  = new Log(ln, 5);
        Log log10 = new Log(ln, 10);

        SystemFunction f = new SystemFunction(
                sin, cos, tg, ctg, sec, csc,
                ln, log3, log5, log10
        );

        
        exportReport(sin, -5, 5, 0.1, "csv_sin.csv");
        exportReport(cos, -5, 5, 0.1, "csv_cos.csv");
        exportReport(tg, -5, 5, 0.1, "csv_tg.csv");
        exportReport(ctg, -5, 5, 0.1, "csv_ctg.csv");
        exportReport(sec, -5, 5, 0.1, "csv_sec.csv");
        exportReport(csc, -5, 5, 0.1, "csv_csc.csv");

        
        exportReport(ln, 0.1, 10, 0.1, "csv_ln.csv");
        exportReport(log3, 0.1, 10, 0.1, "csv_log3.csv");
        exportReport(log5, 0.1, 10, 0.1, "csv_log5.csv");
        exportReport(log10, 0.1, 10, 0.1, "csv_log10.csv");

        
        exportReport(f, -10, 10, 0.01, "csv_system.csv");

        System.out.println("CSV reports generated in " + Path.of(REPORTS_DIR).toAbsolutePath());
    }

    private static void exportReport(MathFunction function, double from, double to, double step, String fileName) {
        Path path = Path.of(REPORTS_DIR, fileName).toAbsolutePath();
        CsvExporter.export(function, from, to, step, path.toString());
        System.out.println("Generated: " + path);
    }
}
