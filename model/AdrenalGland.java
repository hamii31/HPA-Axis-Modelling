class AdrenalGland {

    /**
     * The concentration C(t) satisfies a differential equation with delay
     * where kc is a degradation rate of CORT and the coefficient kca relates to the driving (feedforward) signal
     * from the pituitary to the adrenal gland. The delay Ï„ reflects the time required for the CORT synthesis
     */
    public double C_t(Parameters p, double CORT, double ACTH_delayed) {
        return -(p.k_c() * CORT) + (p.k_ca() * ACTH_delayed);
    }
}
