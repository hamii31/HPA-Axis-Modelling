public record Parameters(
    double k_r, double T_r, double t_0, // Hypothalamus (degradation rate of CRH, pulsation period of CRH, because of the exponential function Fv(V))
    double k_a, double k_ah, double A_0, // ACTH (degradation rate of ACTH, drive from hypothalamus to pituitary, permanent component of ACTH pulsation rate)
    double k_v, double k_vh, double V_0, double k_s, double delta, // V (leakage rate of V, drive from hypothalamus to V, minimum action potential, decay rate of V, firing threshold for V)
    double k_c, double k_ca, double tau, // CORT (degradation rate of CORT, drive from pituitary to adrenal, the delay for CORT synthesis in minutes)
    double h_c, double F_0 // feedback (half-range point of repressor function F_a(C), minimal value of F_a(C))
) {
    public static Parameters churilovExponential() {
        return new Parameters(
            0.028, 20, 30,
            0.7, 60, 0.6,
            0.005, 0.055, 0.05, 0.5, 3.5,
            0.07, 0.05, 15,
            40, 0.1
            );
    }
}
