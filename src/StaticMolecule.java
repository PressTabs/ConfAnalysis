import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record StaticMolecule(List<StaticAtom> atoms, List<StaticBond> bonds, List<StaticGroup> groups, List<StaticDihedral> dihedrals) {
    public StaticMolecule(List<StaticAtom> atoms) {

        List<StaticBond> bonds = new ArrayList<>();
        List<StaticGroup> groups = new ArrayList<>();
        List<StaticDihedral> dihedrals = new ArrayList<>();

        //Perhaps this should be used in place of the list, but it's fine.
        Map<StaticAtom, StaticGroup> atomToGroupMap = new HashMap<>();

        int numAtoms = atoms.size();
        for (int i = 0; i < numAtoms; i++) {
            StaticAtom ithAtom = atoms.get(i);
            for (int j = 0; j < numAtoms; j++) {
                if (i == j) {
                    continue;
                }

                StaticAtom jthAtom = atoms.get(j);
                if (ithAtom.bondedWith(jthAtom)) {
                    bonds.add(ithAtom.bondTo(jthAtom));
                }
            }
        }

        for (StaticAtom atom : atoms) {
            List<StaticBond> atomCenteredBonds = new ArrayList<>();
            for (StaticBond possibleBonds : bonds) {
                //The equality operator works here because the pointers should have the same address
                if (atom == possibleBonds.from()) {
                    atomCenteredBonds.add(possibleBonds);
                }
            }

            StaticGroup group = new StaticGroup(atom, atomCenteredBonds);
            groups.add(group);
            atomToGroupMap.put(atom, group);
        }

        for (StaticGroup group : groups) {

            int numBonds = group.bonds().size();
            for (int i = 0; i < numBonds; i++) {

                StaticBond fromAngle = group.bonds().get(i);
                for (int j = 0; j < numBonds; j++) {
                    if (i == j) continue;

                    StaticBond internuclearAxis = group.bonds().get(j);
                    StaticGroup toGroup = atomToGroupMap.get(internuclearAxis.to());

                    for (StaticBond toAngle : toGroup.bonds()) {
                        //Prevents selection of the center atom of 'group' as being selected for the dihedral
                        if (group.centralAtom() == toAngle.to()) continue;
                        dihedrals.add(new StaticDihedral(internuclearAxis, fromAngle, toAngle));
                    }
                }
            }
        }

        this(atoms, bonds, groups, dihedrals);
    }
}
