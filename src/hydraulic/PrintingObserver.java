package hydraulic;

import java.util.Arrays;

import static java.lang.System.*;

public class PrintingObserver implements SimulationObserver {

    private int countNotifications = 0;
    private int countErrorNotifications = 0;

    @Override
    public void notify(Level level, String type, String name, double inFlow, double... flows) {
        switch (level) {
            case STATUS -> {
                out.println(type + " " + name + ": ");
                if (exists(inFlow)) {
                    out.println("\t-> in flow=" + inFlow);
                }
                if (exists(flows)) {
                    out.println("\t<- out flow=" + Arrays.toString(flows));
                }
                countNotifications++;
            }
            case ERROR -> {
                err.println(type + " " + name + " inFlow is " + inFlow + " but maximum flow is " + flows[0]);
                countErrorNotifications++;
            }
            default -> err.println("Unknown notification level");
        }
    }

    public int getCount() {
        return countNotifications;
    }

    public int getErrorCount() {
        return countErrorNotifications;
    }

    static boolean exists(double... flows) {
        boolean res = true;
        for (double f : flows) {
            res &= !Double.isNaN(f);
        }
        return res;
    }
}
