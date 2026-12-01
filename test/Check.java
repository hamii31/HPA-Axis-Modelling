import java.util.List;

public class Check {
    public static void main(String[] args) {
        SimulationResult r = Main.simulation(Parameters.churilovExponential(), new HypothalamicNuclei(), new AnteriorPituitary(), new AdrenalGland(), 0.1, 0.1, 0.01, 1440);

        List<Double> f = r.firingTimes;

        double min = 1e9;
        double max = 0;

        for (int i = 1; i < f.size(); i++) {
            double isi = f.get(i) - f.get(i - 1);
            min = Math.min(min, isi);
            max = Math.max(max, isi);
        }

        boolean ok = f.size() == 23 && Math.abs(min - 54.0) < 0.05 && Math.abs(max - 74.4) < 0.05;
        System.out.println(ok ? "PASS" : "FAIL: n=" + f.size() + "min=" + min + "max=" + max);
    }
}
