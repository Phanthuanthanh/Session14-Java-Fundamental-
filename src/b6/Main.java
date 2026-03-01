package b6;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Patient> list = new ArrayList<>();
        list.add(new Patient("Lan", 30, "Tim mạch"));
        list.add(new Patient("Hùng", 45, "Nội tiết"));
        list.add(new Patient("Mai", 28, "Tim mạch"));

        Map<String, List<Patient>> map = new HashMap<>();

        for (Patient p : list) {
            if (!map.containsKey(p.department)) {
                map.put(p.department, new ArrayList<>());
            }
            map.get(p.department).add(p);
        }

        for (Map.Entry<String, List<Patient>> entry : map.entrySet()) {
            System.out.println("Key \"" + entry.getKey() + "\" -> Value " + entry.getValue());
        }

        String maxDept = "";
        int maxSize = 0;

        for (Map.Entry<String, List<Patient>> entry : map.entrySet()) {
            if (entry.getValue().size() > maxSize) {
                maxSize = entry.getValue().size();
                maxDept = entry.getKey();
            }
        }

        System.out.println("Khoa " + maxDept + " dang dong nhat (" + maxSize + " benh nhan)");
    }
}
