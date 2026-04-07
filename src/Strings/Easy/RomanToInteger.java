package Strings.Easy;

import java.util.HashMap;

/**
 * Approach
 * 1.We can solve this efficiently by:
 * 2.Reading the string from right to left.
 * 3.Keeping track of the previous numeral's value.
 * 4.If the current numeral's value is less than the previous one, we subtract it (because it's a subtractive case like IV, IX, etc.).
 * 5.Otherwise, we add it.
 * =======================================================
 * Example: MCMXCIV = 1994
 * Read right-to-left:
 * V (5) → add → total = 5
 * I (1) < 5 → subtract → total = 4
 * C (100) > 1 → add → total = 104
 * X (10) < 100 → subtract → total = 94
 * M (1000) > 10 → add → total = 1094
 * C (100) < 1000 → subtract → total = 994
 * M (1000) > 100 → add → total = 1994
 *
 */
public class RomanToInteger {
    public static void main(String[] args) {
        RomanToInteger converter = new RomanToInteger();

        System.out.println(converter.romanToInt("III"));      // 3
        System.out.println(converter.romanToInt("LVIII"));    // 58
        System.out.println(converter.romanToInt("MCMXCIV"));  // 1994
    }

    public int romanToInt(String s) {

        // Map Roman numerals to their integer values
        HashMap<Character, Integer> romanMap = new HashMap<>();
        romanMap.put('I', 1);
        romanMap.put('V', 5);
        romanMap.put('X', 10);
        romanMap.put('L', 50);
        romanMap.put('C', 100);
        romanMap.put('D', 500);
        romanMap.put('M', 1000);

        int total = 0;
        int prevValue = 0;

        //Read from left to right
        for (int i = s.length() - 1; i >= 0; i--) {
            char currentChar = s.charAt(i);
            int currentValue = romanMap.get(currentChar);

            // If current value is less than previous, subtract it
            // Example: IV → current=I(1), prev=V(5) → 1 < 5 → subtract

            if (currentValue < prevValue) {
                total -= currentValue;
            } else {
                total += currentValue;
            }
            prevValue = currentValue;

        }

        return total;
    }


    //Another option =======================

    /**
     * Roman subtraction rule refresher
     *
     * Subtraction happens only when:
     * I before V or X
     * X before L or C
     * C before D or M
     *
     * Numerically:
     *
     * 1 before 5 or 10
     * 10 before 50 or 100
     * 100 before 500 or 1000
     * Notice a pattern?
     * 👉 Right-side value is at least 5× bigger
     * @param s
     * @return
     */
    public int romanToInt2(String s) {
        int ans = 0, num = 0;

        // Process from right to left
        for (int i = s.length() - 1; i >= 0; i--) {
            num = switch (s.charAt(i)) {
                case 'I' -> 1;
                case 'V' -> 5;
                case 'X' -> 10;
                case 'L' -> 50;
                case 'C' -> 100;
                case 'D' -> 500;
                case 'M' -> 1000;
                default -> num;
            };

            // The key insight: if 4 * num is less than current ans,
            // we need to subtract (it's a subtractive case)
            if (4 * num < ans) {
                ans -= num;
            } else {
                ans += num;
            }
        }

        return ans;
    }
}

