package TwoPointer.Easy;

public class MergeStringsAlternatively {

    static void main() {


        String str1 = "abc";
        String str2 = "xyz";
        String res = findMergeStringsAlternatively(str1, str2);
        System.out.println(res);
    }

    private static String findMergeStringsAlternatively(String str1, String str2) {

        StringBuilder result = new StringBuilder();
        int i = 0;
        int j = 0;

        while (i < str1.length() && j < str2.length()) {
            result.append(str1.charAt(i++));
            result.append(str2.charAt(j++));
        }

        while (i < str1.length()) {
            result.append(str1.charAt(i++));
        }

        while (j < str2.length()) {
            result.append(str2.charAt(j++));
        }
        return result.toString();
    }
}
