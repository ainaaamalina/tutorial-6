//SECTION B QUESTION 17
import java.util.Scanner;
import java.util.Stack;

public class InfixPostfixConverter {

    
    static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/' || op == '%') return 2;
        return 0;
    }

    static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '%';
    }

    static String toRPN(String infix) {
        StringBuilder output = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        int i = 0;

        while (i < infix.length()) {
            char c = infix.charAt(i);

            if (Character.isWhitespace(c)) {
                i++;
            } else if (Character.isDigit(c) || c == '.') {
                
                int start = i;
                while (i < infix.length()
                        && (Character.isDigit(infix.charAt(i)) || infix.charAt(i) == '.')) {
                    i++;
                }
                output.append(infix, start, i).append(' ');
            } else if (c == '(') {
                stack.push(c);
                i++;
            } else if (c == ')') {
                
                while (!stack.isEmpty() && stack.peek() != '(') {
                    output.append(stack.pop()).append(' ');
                }
                if (!stack.isEmpty()) stack.pop(); 
                i++;
            } else if (isOperator(c)) {
                
                while (!stack.isEmpty() && stack.peek() != '('
                        && precedence(stack.peek()) >= precedence(c)) {
                    output.append(stack.pop()).append(' ');
                }
                stack.push(c);
                i++;
            } else {
                i++; 
            }
        }

        
        while (!stack.isEmpty()) {
            output.append(stack.pop()).append(' ');
        }
        return output.toString().trim();
    }

       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter arithmetic expression: ");
        String infix = sc.nextLine();
        System.out.println(toRPN(infix));
        sc.close();
    }
}
