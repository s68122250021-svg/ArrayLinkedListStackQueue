import java.util.Stack;

public class Q3_BracketChecker {

    static boolean isBalanced(String text) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (!isMatchingPair(top, ch)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    static boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')') ||
                (open == '[' && close == ']') ||
                (open == '{' && close == '}');
    }

    public static void main(String[] args) {
        String test1 = "{A + [B * (C + D)]}";
        String test2 = "{A + [B * (C + D)]";

        System.out.println("Input: " + test1);
        System.out.println("Output: " + (isBalanced(test1) ? "Balanced" : "Not Balanced"));

        System.out.println();

        System.out.println("Input: " + test2);
        System.out.println("Output: " + (isBalanced(test2) ? "Balanced" : "Not Balanced"));
    }
}