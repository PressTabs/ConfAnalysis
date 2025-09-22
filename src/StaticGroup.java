import java.util.ArrayList;
import java.util.List;

public record StaticGroup(StaticAtom centralAtom, List<StaticBond> bonds, List<List<Double>> bondAnglesRadians) {
    public StaticGroup(StaticAtom centralAtom, List<StaticBond> bonds) {

        List<List<Double>> bondAnglesRad = new ArrayList<>();

        for (StaticBond fromBond : bonds) {
            List<Double> bondAnglesFromBond = new ArrayList<>();
            for (StaticBond toBond : bonds) {
                bondAnglesFromBond.add(fromBond.bondAngleRadians(toBond));
            }

            bondAnglesRad.add(bondAnglesFromBond);
        }

        this(centralAtom, bonds, bondAnglesRad);
    }
}
