class AnteriorPituitary {

    public double A_t(Parameters p, double t, AdrenalGland a, double V, double ACTH, double CRH, double CORT) {
        return -(p.k_a() * ACTH) + (p.A_0() + p.k_ah() * CRH) * a.F_a(Parameters.churilovExponential(), CORT) * F_v(Parameters.churilovExponential(), V);
    }

    public double F_v(Parameters p, double V) {
        return Math.pow(Math.E, -(p.k_s() * V));
    }

    public double V_t(Parameters p, double t, AdrenalGland a, double V, double CRH, double CORT) {
        return -(p.k_v() * V) + (p.V_0() + p.k_vh() * CRH) * a.F_a(Parameters.churilovExponential(), CORT);
    }
}
