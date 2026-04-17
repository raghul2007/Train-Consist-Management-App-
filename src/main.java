import java.util.*;
import java.util.stream.Collectors;

// Bogie class
class Bogie {
    String name;
    String type;

    Bogie(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return name + " (" + type + ")";
    }
}

// Main class
public class TrainConsistApp {
    public static void main(String[] args) {

        // Create list of bogies
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("B1", "Sleeper"));
        bogies.add(new Bogie("B2", "AC Chair"));
        bogies.add(new Bogie("B3", "Sleeper"));
        bogies.add(new Bogie("B4", "First Class"));
        bogies.add(new Bogie("B5", "AC Chair"));

        // Group bogies by type
        Map<String, List<Bogie>> groupedBogies =
                bogies.stream()
                        .collect(Collectors.groupingBy(Bogie::getType));

        // Print result
        for (String key : groupedBogies.keySet()) {
            System.out.println("Type: " + key);
            System.out.println("Bogies: " + groupedBogies.get(key));
            System.out.println();
        }
    }
}