package Strings.Easy;

/**
 * Longest Common Prefix
 * Easy
 * Topics
 * Company Tags
 * You are given an array of strings strs. Return the longest common prefix of all the strings.
 * <p>
 * If there is no longest common prefix, return an empty string "".
 * <p>
 * Example 1:
 * <p>
 * Input: strs = ["bat","bag","bank","band"]
 * <p>
 * Output: "ba"
 * Example 2:
 * <p>
 * Input: strs = ["dance","dag","danger","damage"]
 * <p>
 * Output: "da"
 * Example 3:
 * <p>
 * Input: strs = ["neet","feet"]
 * <p>
 * Output: ""
 */
public class longestCommonPrefix {

    static void main() {

        String[] strs = {"bat", "bag", "bank", "band"};

        String str = findlongestCommonPrefix(strs);
        System.out.println(str);
    }

    private static String findlongestCommonPrefix(String[] strs) {

        String first = strs[0];

        for (int i = 0; i < first.length(); i++) {

            char ch = first.charAt(i);

            for (int j = 1; j < strs.length; j++) {

                if (strs[j].charAt(i) != ch) {
                    return first.substring(0, i);
                }
            }
        }
        return first;
    }
}
