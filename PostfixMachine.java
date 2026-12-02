//SECTION B QUESTION 18
import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {

    static int apply(int operand1, int operand2, String op) {
        switch (op) {
            case "+": return operand1 + operand2;
            case "-": return operand1 - operand2;
            case "*": return operand1 * operand2;
            default:  return operand1 / operand2;  
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter postfix expression: ");
        String line = sc.nextLine().trim();
        sc.close();

        String[] tokens = line.split("\\s+");
        Stack<Integer> stack = new Stack<>();
        boolean foundEnd = false;

        for (String token : tokens) {
            if (token.equals(";")) {
                foundEnd = true;                   
                break;
            } else if (token.equals("+") || token.equals("-")
                    || token.equals("*") || token.equals("/")) {
                int operand2 = stack.pop();         
                int operand1 = stack.pop();         
                stack.push(apply(operand1, operand2, token));
            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        if (!foundEnd) {
            System.out.println("ERROR: no END OF STRING in the expression");
        } else {
            System.out.println(stack.pop());
        }
    }
}
