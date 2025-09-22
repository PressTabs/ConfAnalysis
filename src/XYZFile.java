import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public record XYZFile(int numAtoms, List<StaticAtom> atoms) {
    public XYZFile(File file) throws FileNotFoundException, ParseException {
        Scanner scanner = new Scanner(file);

        int numAtoms = scanner.nextInt();
        List<StaticAtom> atoms = new ArrayList<>();

        while(scanner.hasNextLine()) {
            String atomLabel = scanner.next();
            Element element = Element.fromString(atomLabel);

            double x = scanner.nextDouble();
            double y = scanner.nextDouble();
            double z = scanner.nextDouble();

            atoms.add(new StaticAtom(element, new Vector3(x, y, z)));
        }

        this(numAtoms, atoms);
    }

    public StaticMolecule toStaticMolecule() {
        return new StaticMolecule(this.atoms);
    }
}
