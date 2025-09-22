public record StaticAtom(Element element, Vector3 position) {

    private static final double acceptableError = 0.1;

    public boolean bondedWith(StaticAtom rhs) {
        return ((this.position.sub(rhs.position)).length() <
                this.element.covalentRadius + rhs.element.covalentRadius + acceptableError);
    }

    public StaticBond bondTo(StaticAtom rhs) {
        return new StaticBond(this, rhs);
    }
}
