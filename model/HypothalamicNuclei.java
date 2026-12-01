class HypothalamicNuclei {
    private final double K_R = 0.028; // degradation rate of CRH
    private final double T_R = 20; // pulsation period of CRH
    private final double CIRCADIAN_FREQUENCY = (2 * Math.PI) / (double) 1440;
    private final double T_0 = 30; // because of the exponential function Fv(V)

    public double getDegradationRate() {
        return K_R;
    }

    public double getPulsationPeriod() {
        return T_R;
    }

    public double getCircardianFrequency() {
        return CIRCADIAN_FREQUENCY;
    }

    public double H_t(double t) {
        return Hr_t(t) * Hc_t(t);
    }

    public double Hc_t(double t) {
        return 0.55 - 0.45 * Math.cos(CIRCADIAN_FREQUENCY * (t - T_0));
    }

    public double Hr_t(double t) {
        return Math.pow(Math.E, -(K_R * (t % T_R)));
    }
}
