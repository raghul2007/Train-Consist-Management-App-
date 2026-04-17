import java.util.*;
import java.util.stream.*;

class Bogie {
    String name;
    int capacity;

    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }
}

public class TrainConsistApp {
    public static void main(String[] args) {

        // Create list of bogies
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("B1", 72));
        bogies.add(new Bogie("B2", 50));
        bogies.add(new Bogie("B3", 72));
        bogies.add(new Bogie("B4", 30));

        // Calculate total seats using map + reduce
        int totalSeats = bogies.stream()
                .map(b -> b.getCapacity())
                .reduce(0, Integer::sum);

        // Print result
        System.out.println("Total Seating Capacity: " + totalSeats);
    }
}