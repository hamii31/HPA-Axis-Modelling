class AdrenalGland {

    /**
     * The concentration C(t) satisfies a differential equation with delay
     * where kc is a degradation rate of CORT and the coefficient kca relates to the driving (feedforward) signal
     * from the pituitary to the adrenal gland. The delay Ï„ reflects the time required for the CORT synthesis
     */
    public double C_t(Parameters p, double t, double CORT, double ACTH_delayed) {
        return -(p.k_c() * CORT) + (p.k_ca() * ACTH_delayed);
    }

    /**
     * The function Fa(C) describes a feedback from CORT to ACTH and V. It is decreasing in C to ensure an
     * inhibition of the ultradian amplitude and frequency when the level of CORT increases. With the increase of C(t)
     * the right-hand side of (2) and the excitatory input I(t) decrease, so the level of A(t) also decreases (is inhibited)
     * and the impulses of V(t) become sparser. In our simulations the function Fa(C) is taken to represent repression
     * Michaelisâ€”Menten kinetics where F0, hc are some positive parameters.
     */
    public double F_a(Parameters p, double CORT) {
        return p.F_0() + (1 / (1 + (CORT / p.h_c())));
    }
}
