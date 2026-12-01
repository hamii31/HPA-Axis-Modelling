class AnteriorPituitary {
    public double initialACTHLevel;

    private final double DELTA = 3.5; // firing threshold for V
    private final double K_A = 0.7; // degradation rate of ACTH
    private final double K_AH = 60; // drive from hypothalamus to pituitary
    private final double A_0 = 0.6; // permanent component of ACTH pulsation rate
    private final double K_S = 0.5;  // decay rate of V
    private final double K_V = 0.005; // leakage rate of V
    private final double V_0 = 0.05; // minimum action potential;
    private final double K_VH = 0.055; // drive from hypothalamus to V

    public AnteriorPituitary(double initialACTHLevel) {
        this.initialACTHLevel = initialACTHLevel;
    }

    public double getDelta() {
        return DELTA;
    }

    public double getDegradationRate() {
        return K_A;
    }

    public double getHypothalamusToPituitaryDrive() {
        return K_AH;
    }

    public double getPermaComponentOfACTHPulseRate() {
        return A_0;
    }

    public double getDecayRateOfV() {
        return K_S;
    }

    public double getLeakageRateOfV() {
        return K_V;
    }

    public double getMinimumActionPotential() {
        return V_0;
    }

    public double getHypothalamusVDrive() {
        return K_VH;
    }

    public double A_t(double t, AdrenalGland a, double V, double ACTH, double CRH, double CORT) {
        return -(K_A * ACTH) + (A_0 + K_AH * CRH) * a.F_a(CORT) * F_v(V);
    }

    public double F_v(double V) {
        return Math.pow(Math.E, -(K_S * V));
    }

    public double V_t(double t, AdrenalGland a, double V, double CRH, double CORT) {
        return -(K_V * V) + (V_0 + K_VH * CRH) * a.F_a(CORT);
    }
}
