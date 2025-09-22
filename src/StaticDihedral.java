public record StaticDihedral(StaticBond internuclearAxis, StaticBond fromAngle, StaticBond toAngle, double dihedralAngleRadians) {
    public StaticDihedral(StaticBond internuclearAxis, StaticBond fromAngle, StaticBond toAngle) {
        double dihedralAngleRadians = internuclearAxis.dihedralAngleRadians(fromAngle, toAngle);
        this(internuclearAxis, fromAngle, toAngle, dihedralAngleRadians);
    }
}
