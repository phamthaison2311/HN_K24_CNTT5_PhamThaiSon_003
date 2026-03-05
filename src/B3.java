import java.util.Scanner;
import java.util.Stack;

public class B3 {
    public static void main(String[] args) {
        // Vết chương trình kiểm tra tính hợp lệ của các dấu ngoặc trong một biểu thức toán học
        // Cấu trúc dữ liệu: Stack
        // kiểm tra các dấu ngoặc: (), {}, []
        // Các ký tự khác nhau như các chữ cái, con số và toán tử, phải được bỏ qua
        Scanner input = new Scanner(System.in);
        System.out.println("Nhập biểu thức toán học: ");
        String expression = input.nextLine();
        if (expression.trim().isEmpty()) {
            System.out.println("Lỗi: Biểu thức không hợp lệ.");
            return;
        }
        Stack<Character> stack = new Stack<>();
        boolean isValid = true;
        for (char c : expression.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) {
                    isValid = false;
                    break;
                }
            }
        }
        if (!stack.isEmpty()) {
            isValid = false;
        }

        if (isValid) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
