import java.util.Stack;

public class BackspaceStringCompare {
    public static boolean backspaceCompare(String s, String t) {
        Stack<Character> stackS = new Stack<>();
        Stack<Character> stackT = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '#') {
                stackS.pop();
            } else {
                stackS.push(s.charAt(i));
            }
        }
        for(int i = 0; i < t.length(); i++) {
            if (t.charAt(i) == '#') {
                stackT.pop();
            } else {
                stackT.push(t.charAt(i));
            }
        }
        return stackS.equals(stackT);
    }

    public static void main(String[] args) {
        System.out.println(backspaceCompare("ab#c", "ad#c"));
        System.out.println(backspaceCompare("ab35#c", "ab#35c"));
        System.out.println(backspaceCompare("tb#l5d#", "td#l5e#"));
    }
}
