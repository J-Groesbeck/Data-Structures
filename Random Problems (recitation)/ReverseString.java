public class ReverseString {
    public static void ReverseStringBySwapping(char[] str) {
        int n = str.length;

        for (int i = 0; i < n / 2; i++) {
            char temp = str[i];
            str[i] = str[n - i - 1];
            str[n - i - 1] = temp;
        }
    }

    public static void main(String[] args) {
        char[] str1 = {'h', 'e', 'l', 'l', 'o'};
        ReverseStringBySwapping(str1);
        System.out.println(str1);
    }
}