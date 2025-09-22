import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws FileNotFoundException, ParseException {
        String filePath = "C:\\Users\\thoma\\IdeaProjects\\ConfAnalysis\\src\\1,3-cyclohexadiene.xyz";

        XYZFile file = new XYZFile(new File(filePath));
        StaticMolecule molecule = file.toStaticMolecule();

        System.out.println("Printing all the dihedral angles within the molecule:");
        for (StaticDihedral dihedral : molecule.dihedrals()) {
            System.out.println(dihedral.dihedralAngleRadians() * 180 / Math.PI);
        }

        System.out.println();
        for (StaticGroup group : molecule.groups()) {
            for (List<Double> ithAngles : group.bondAnglesRadians()) {
                for (Double ijthAngles : ithAngles) {
                    System.out.println(ijthAngles.doubleValue() * 180 / Math.PI);
                }
            }
        }
    }
}