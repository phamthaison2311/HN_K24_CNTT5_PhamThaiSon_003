import java.util.*;

public class B1 {
    public static void main(String[] args) {
        // Xây dựng chương trình quản lý vận chuyển của đơn hàng trong ngày
        Scanner sc = new Scanner(System.in);
        List<Double> list = new ArrayList<Double>();
        Set<Double> set = new HashSet<Double>();
        System.out.print("Nhập số lượng đơn hàng: ");
        int n = Integer.parseInt(sc.nextLine());
        if (n <= 0) {
            System.out.println("Lỗi: Số lượng đơn hàng không hợp lệ.");
        }
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập phí vận chuyển cho đơn hàng " + (i + 1) + ": ");
            double fee = Double.parseDouble(sc.nextLine());
            if (fee < 0) {
                System.out.println("Lỗi: Phí vận chuyển không hợp lệ.");
                return;
            }
            list.add(fee);
            set.add(fee);
        }
        // a. Tìm mức phí vận chuyển thấp nhất và cao nhất
        double min = Collections.min(list);
        double max = Collections.max(list);
        System.out.println("Min: " + min + ", Max: " + max);
        // b. Tính tổng donah thu phí vận chuyển và phí trung bình mỗi đơn
        float sum = 0;
        for (Double d : list) {
            sum += d;
        }

        float avg = sum / list.size();
        System.out.println("Average: " + avg);
        // c. Hiển thị danh sách các mức phí duy nhất (không trùng) theo thứ tự giảm dần
        List<Double> uniqueFees = new ArrayList<>(set);
        Collections.sort(uniqueFees, Collections.reverseOrder());
        System.out.println("Unique (Desc): " + uniqueFees);
        // d. Đếm số lượng đơn hàng có phí hỏa tốc (phí >= 50.0)
        int count =0;
        for (Double d : list) {
            if (d >= 50.0) {
                count++;
            }
        }
        System.out.println("Express: " + count);
    }
}
