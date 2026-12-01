class HypothalamicNuclei {
    private final double CIRCADIAN_FREQUENCY = (2 * Math.PI) / (double) 1440;

    public double getCircardianFrequency() {
        return CIRCADIAN_FREQUENCY;
    }

    public double H_t(Parameters p, double t) {
        return Hr_t(p, t) * Hc_t(p, t);
    }

    public double Hc_t(Parameters p, double t) {
        return 0.55 - 0.45 * Math.cos(CIRCADIAN_FREQUENCY * (t - p.t_0()));
    }

    public double Hr_t(Parameters p, double t) {
        return Math.pow(Math.E, -(p.k_r() * (t % p.T_r())));
    }
}
