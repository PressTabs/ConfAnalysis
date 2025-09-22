public record StaticBond(StaticAtom from, StaticAtom to) {

    private static final double[] equilibriumLength = {
            BondLength.CARBON_CARBON.bondLength,
            BondLength.CARBON_HYDROGEN.bondLength,
            BondLength.HYDROGEN_CARBON.bondLength,
            BondLength.HYDROGEN_HYDROGEN.bondLength
    };

    public double bondLength() {
        return to.position().sub(from.position()).length();
    }

    public double equilibriumLength() {
        return equilibriumLength[from.element().ordinal() * 2 + to.element().ordinal()];
    }

    private Vector3 bondVector() {
        return to.position().sub(from.position());
    }

    //this.from() and toProject.from() must be equal
    private Vector3 projectToPlane(StaticBond toProject) {
        return this.bondVector().cross(toProject.bondVector().cross(this.bondVector()));
    }

    //this.from() & fromAngle.from() must be equal, this.to() & toAngle.to() must be equal
    public double dihedralAngleDegrees(StaticBond fromAngle, StaticBond toAngle) {
        Vector3 dihedralVec1 = this.projectToPlane(fromAngle);
        Vector3 dihedralVec2 = this.projectToPlane(toAngle);

        return dihedralVec1.angleDegrees(dihedralVec2);
    }

    public double dihedralAngleRadians(StaticBond fromAngle, StaticBond toAngle) {
        Vector3 dihedralVec1 = this.projectToPlane(fromAngle);
        Vector3 dihedralVec2 = this.projectToPlane(toAngle);

        return dihedralVec1.angleRadians(dihedralVec2);
    }

    //this.from() & toBond.from() must be equal
    public double bondAngleDegrees(StaticBond toBond) {
        return this.bondVector().angleDegrees(toBond.bondVector());
    }

    //this.from() & toBond.from() must be equal
    public double bondAngleRadians(StaticBond toBond) {
        return this.bondVector().angleRadians(toBond.bondVector());
    }
}
