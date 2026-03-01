import java.util.LinkedHashSet;
import java.util.Set;

public class b1 {
    public static void main(String[] args) {

        Set<String> danhSach = new LinkedHashSet<>();

        danhSach.add("Phan Thuận Thành – Quảng Bình");
        danhSach.add("Nguyễn Đức Anh – Thái Bình");
        danhSach.add("Nguyễn Đình Sơn – Yên Bái");


        System.out.println("Danh sách gọi khám:");
        for (String ten : danhSach) {
            System.out.println(ten);
        }
    }
}