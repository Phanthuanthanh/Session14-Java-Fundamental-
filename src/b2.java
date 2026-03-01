import java.util.*;

public class b2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<String, String> medicineMap = new HashMap<>();

        medicineMap.put("T01", "Paracetamol");
        medicineMap.put("T02", "Ibuprofen");
        medicineMap.put("T03", "Amoxicillin");
        medicineMap.put("T04", "Vitamin C");
        medicineMap.put("T05", "Aspirin");

        System.out.print("Nhap ma thuoc: ");
        String code = sc.nextLine();

        if (medicineMap.containsKey(code)) {
            System.out.println("Ten thuoc: " + medicineMap.get(code));
        } else {
            System.out.println("Thuoc khong ton tai");
        }
    }
}