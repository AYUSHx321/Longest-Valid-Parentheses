
import java.util.Scanner;
import java.util.Stack;

public class longestValidParentheses{

    public static int longestValidParentheses(String str) {

        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int maxLength = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == '(') {
                stack.push(i);
            } 
            else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                } 
                else {
                    int currentLength = i - stack.peek();

                    if (currentLength > maxLength) {
                        maxLength = currentLength;
                    }
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter parentheses string: ");
        String str = sc.nextLine();

        int result = longestValidParentheses(str);

        System.out.println("Longest valid parentheses length: " + result);

        sc.close();
    }
}
