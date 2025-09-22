import java.text.ParseException;

public enum Element {
    CARBON(0.76),
    HYDROGEN(0.31);

    public final double covalentRadius;

    Element(double covalentRadius) {
        this.covalentRadius = covalentRadius;
    }

    public static Element fromString(String from) throws ParseException {
        return switch (from) {
            case "C" -> CARBON;
            case "H" -> HYDROGEN;
            default -> throw new ParseException("Cannot parse string " + from + " to element", 0);
        };
    }
}

