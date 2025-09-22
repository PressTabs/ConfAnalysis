public enum BondLength {
    CARBON_CARBON(1.54),
    CARBON_HYDROGEN(1.12),
    HYDROGEN_CARBON(1.12),
    HYDROGEN_HYDROGEN(0.74);

    public final double bondLength;

    BondLength(double bondLength) {
        this.bondLength = bondLength;
    }
}
