package TwoPointer.Easy;

//Two pointer approach
public class ReverseString {

    static void main() {
        char[] s = {'n', 'e', 'e', 't'};

        char[] chars = findReverseString(s);
        System.out.println(chars);
    }

    private static char[] findReverseString(char[] s) {

        int start = 0;
        int end = s.length - 1;
        while (start < end) {

            char temp = s[start];
            s[start] = s[end];
            s[end] = temp;
            start++;
            end--;
        }

        return s;
    }

    /*
    String original = "Hello";
    String reversed = "";
    for (int i = original.length() - 1; i >= 0; i--) {
         reversed += original.charAt(i);
    }
    */
}
