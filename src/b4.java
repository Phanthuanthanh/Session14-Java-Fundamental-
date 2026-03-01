import java.util.*;

public class b4 {
    public static void main(String[] args) {

        List<String> diseases = Arrays.asList(
                "Cúm A",
                "Sốt xuất huyết",
                "Cúm A",
                "Covid-19",
                "Cúm A",
                "Sốt xuất huyết"
        );

        TreeMap<String, Integer> map = new TreeMap<>();

        for (String disease : diseases) {
            if (map.containsKey(disease)) {
                map.put(disease, map.get(disease) + 1);
            } else {
                map.put(disease, 1);
            }
        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ca");
        }
    }
}