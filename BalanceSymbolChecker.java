//SECTION B QUESTION 19
import java.util.Scanner;
import java.util.Stack;

public class BalanceSymbolChecker {

    static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '[') {
                stack.push(ch);                       
            } else if (ch == ')' || ch == ']') {
                if (stack.isEmpty()) return false;    
                char top = stack.pop();
                if ((ch == ')' && top != '(') || (ch == ']' && top != '[')) {
                    return false;                    
                }
            }
           
        }
        return stack.isEmpty();                       
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter expression: ");
        String line = sc.nextLine().trim();
        sc.close();

        if (!line.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
        } else {
            String expr = line.substring(0, line.length() - 1); 
            System.out.println(isBalanced(expr) ? "Balance" : "Unbalance");
        }
    }
}
