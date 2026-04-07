package Arrays.Medium;

import java.util.HashSet;
import java.util.Set;

/**
 * 1 . Put all numbers in a HashSet so we can check "does this number exist?" in O(1) time.
 * <p>
 * 2.  Only start from the BEGINNING of a sequence
 * - How do you know if a number is the start of a sequence?
 * - If num - 1 does NOT exist in the set, then num is a start!
 * num = 2  → is (2-1)=1 in set? NO  → 2 is a START ✅
 * num = 3  → is (3-1)=2 in set? YES → 3 is NOT a start ❌ (skip it)
 * num = 4  → is (4-1)=3 in set? YES → 4 is NOT a start ❌ (skip it)
 * num = 5  → is (5-1)=4 in set? YES → 5 is NOT a start ❌ (skip it)
 * num = 10 → is (10-1)=9 in set? NO → 10 is a START ✅
 * num = 20 → is (20-1)=19 in set? NO→ 20 is a START ✅
 * <p>
 * 3.   Starting from num = 2 (it's a start since 1 is not in set):
 * 2 → is 3 in set? YES → move forward, length = 2
 * 3 → is 4 in set? YES → move forward, length = 3
 * 4 → is 5 in set? YES → move forward, length = 4
 * 5 → is 6 in set? NO  → STOP
 * longest = 4 ✅
 */

public class LongestConsecutiveSequence {

    static void main() {

        int[] nums = {2, 20, 4, 10, 3, 4, 5};

        int result = findLongestConsecutiveSequence(nums);
        System.out.println(result);
    }

    private static int findLongestConsecutiveSequence(int[] nums) {

        Set<Integer> set = new HashSet<>();

        int longest = 0;

        //Step 1: Add all numbers to HashSet
        for (int num : nums) {
            set.add(num);
        }


        //Step 2: Loop through each number
        for (int num : nums) {

            // Step 3: Only start counting if this is the START of a sequence
            // A number is a start if (num - 1) is NOT in the set
            if (!set.contains(num - 1)) {

                int currentNum = num;  // Begin from this number
                int length = 1;         //This number itself  = length 1

                //Step 4: Keep going forward as long as next number exists
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    length++;
                }

                //Step 5: Update longest if current sequence is bigger
                longest = Math.max(longest, length);
            }

        }
        return longest;
    }

}
