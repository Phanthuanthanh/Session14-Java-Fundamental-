package b5;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Comparator<Patient> comparator = new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                if (p1.severity != p2.severity) {
                    return p1.severity - p2.severity;
                } else {
                    return p1.arrivalTime - p2.arrivalTime;
                }
            }
        };

        TreeSet<Patient> queue = new TreeSet<>(comparator);

        queue.add(new Patient("Benh nhan A", 3, 800));
        queue.add(new Patient("Benh nhan B", 1, 815));
        queue.add(new Patient("Benh nhan C", 1, 805));

        for (Patient p : queue) {
            System.out.println(p);
        }
    }
}
