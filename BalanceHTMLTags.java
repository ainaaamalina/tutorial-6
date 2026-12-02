//SECTION B QUESTION 20
import java.util.Scanner;
import java.util.Stack;

public class BalanceHTMLTags {

    static boolean isBalanced(String text) {
        Stack<String> stack = new Stack<>();
        int i = 0;

        while (i < text.length()) {
            if (text.charAt(i) == '<') {
                int end = text.indexOf('>', i);
                if (end == -1) return false;           

                
                String tag = text.substring(i + 1, end).replaceAll("\\s+", "").toLowerCase();

                if (tag.equals("p") || tag.equals("b") || tag.equals("i") || tag.equals("u")) {
                    stack.push(tag);                    
                } else if (tag.equals("/p") || tag.equals("/b")
                        || tag.equals("/i") || tag.equals("/u")) {
                    if (stack.isEmpty()) return false;     
                    String open = stack.pop();
                    if (!open.equals(tag.substring(1))) return false;  
                }
                i = end + 1;
            } else {
                i++;                                      
            }
        }
        return stack.isEmpty();                          
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter HTML text: ");
        String line = sc.nextLine();
        sc.close();

        System.out.println(isBalanced(line) ? "Balance" : "Not balance");
    }
}
