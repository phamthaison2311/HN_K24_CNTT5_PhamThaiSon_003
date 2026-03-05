import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class B2 {
    public static void main(String[] args) {
        // Xây dựng chương trình phân loại và thống kê sản phẩm theo doanh mục
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> map = new HashMap<>();
        // Cho phép người dùng nhập vào một chuỗi các danh mục (cách nhau bởi dấu phẩy)
        System.out.println("Nhập chuỗi các danh mục: ");
        String category = sc.nextLine().toLowerCase();
        String [] categories = category.split(",");
        for (String c : categories) {
            c = c.trim();
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        // Thống kê số lần xuất hiện của danh mục (không phân biệt chữ hoa chữ thường)
        System.out.println("Thống kê số lượng sản phẩm theo danh mục:");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.print(entry.getKey() + ": " + entry.getValue());
            if (entry.getValue() > 1) {
                System.out.printf(", ");
            }
        }
        System.out.println("\n");
        // Người dùng nhập 1 tên doanh mục để tra cứu nhanh số lượng
        System.out.println("Nhập tên danh mục cần tìm: ");
        String searchCategory = sc.nextLine().toLowerCase();
        if (map.containsKey(searchCategory)) {
            System.out.println("Số lượng sản phẩm trong danh mục '" + searchCategory + "': " + map.get(searchCategory));
        } else {
            System.out.println("Danh mục '" + searchCategory + "' không tồn tại.");
        }
    }
}
