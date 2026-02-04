import java.util.Stack;

public class ValidParenthesis {
    public static boolean checkParenthesis(String s) {
        // A = [], B = (), C = {}
        Stack<Character> stackA = new Stack<>();
        Stack<Character> stackB = new Stack<>();
        Stack<Character> stackC = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '[') {
                stackA.push(s.charAt(i));
            } else if (s.charAt(i) == ']') {
                if(stackA.isEmpty()) {
                    return false;
                }
                stackA.pop();
            }

            if (s.charAt(i) == '(') {
                stackB.push(s.charAt(i));
            } else if (s.charAt(i) == ')') {
                if(stackB.isEmpty()) {
                    return false;
                }
                stackB.pop();
            }

            if (s.charAt(i) == '[') {
                stackC.push(s.charAt(i));
            } else if (s.charAt(i) == ']') {
                if(stackC.isEmpty()) {
                    return false;
                }
                stackC.pop();
            }
        }
        return stackA.isEmpty() && stackB.isEmpty() & stackC.isEmpty();
    }

    public static boolean checkParenthesisBetter(String s) { // More optimized solution, something is wrong tho, so dont use. Will look into later
        // A = [], B = (), C = {}
        Stack<Character> stack = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '[' || s.charAt(i) == '(' || s.charAt(i) == '[') {
                stack.push(s.charAt(i));
            } else {
                if(stack.isEmpty()) {
                    return false;
                }
                char c = stack.pop();

                if(c == '[' && s.charAt(i) != ']') return false;
                if(c == '(' && s.charAt(i) != ')') return false;
                if(c == '{' && s.charAt(i) != '}') return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(checkParenthesis("[()]{}{[()()]()}"));
        System.out.println(checkParenthesis("[(]"));
    }
}
