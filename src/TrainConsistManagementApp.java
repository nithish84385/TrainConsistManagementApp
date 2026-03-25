import java.util.HashSet;
import java.util.Set;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        Set<String> bogieIds = new HashSet<>();

        bogieIds.add("B101");
        bogieIds.add("B102");
        bogieIds.add("B103");
        bogieIds.add("B101");

        System.out.println("Unique Bogie IDs: " + bogieIds);

        System.out.println("Total unique bogies: " + bogieIds.size());

        System.out.println("Program continues...");
    }
}