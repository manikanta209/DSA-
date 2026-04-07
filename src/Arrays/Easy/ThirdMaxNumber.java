package Arrays.Easy;

import java.util.HashSet;
import java.util.TreeSet;

/**
 * 414. Third Maximum Number
 * Given an integer array nums, return the third distinct maximum number in this array. If the third maximum does not exist, return the maximum number.
 * <p>
 * Example 1:
 * <p>
 * Input: nums = [3,2,1]
 * Output: 1
 * Explanation:
 * The first distinct maximum is 3.
 * The second distinct maximum is 2.
 * The third distinct maximum is 1.
 * Example 2:
 * <p>
 * Input: nums = [1,2]
 * Output: 2
 * Explanation:
 * The first distinct maximum is 2.
 * The second distinct maximum is 1.
 * The third distinct maximum does not exist, so the maximum (2) is returned instead.
 * Example 3:
 * <p>
 * Input: nums = [2,2,3,1]
 * Output: 1
 * Explanation:
 * The first distinct maximum is 3.
 * The second distinct maximum is 2 (both 2's are counted together since they have the same value).
 * The third distinct maximum is 1.
 *
 */
public class ThirdMaxNumber {
    static void main() {

        int[] nums = {1,2,3,4,5,6};
        int result = findThirdMaxNumber(nums);
        System.out.println(result);
    }

    private static int findThirdMaxNumber(int[] nums) {

        // Use a TreeSet to keep elements sorted and distinct
        TreeSet<Integer> set = new TreeSet<>();

        for (int num : nums) {
            set.add(num);

            // If we have more than 3 elements, remove the smallest
            if (set.size() > 3) {
                set.remove(set.first());
            }
        }

        // If we have exactly 3 elements, return the smallest (third maximum)
        // Otherwise, return the largest (maximum)
        return set.size() == 3 ? set.first() : set.last();

        /**
         * class Solution {
         *     public int thirdMax(int[] nums) {
         *         Long max1 = null, max2 = null, max3 = null;
         *
         *         for (int num : nums) {
         *             long n = num;
         *             if ((max1 != null && n == max1) ||
         *                 (max2 != null && n == max2) ||
         *                 (max3 != null && n == max3)) {
         *                 continue; // skip duplicates
         *             }
         *
         *             if (max1 == null || n > max1) {
         *                 max3 = max2;
         *                 max2 = max1;
         *                 max1 = n;
         *             } else if (max2 == null || n > max2) {
         *                 max3 = max2;
         *                 max2 = n;
         *             } else if (max3 == null || n > max3) {
         *                 max3 = n;
         *             }
         *         }
         *
         *         return max3 == null ? max1.intValue() : max3.intValue();
         *     }
         * }
         */


        //===========================Alternative ===================================
        /*
        public int thirdMax(int[] nums) {
    // Initialize with null to handle cases where we haven't found values yet
    Integer first = null;
    Integer second = null;
    Integer third = null;

    for (Integer num : nums) {
        // Skip if we've already seen this number (to maintain distinctness)
        if (num.equals(first) || num.equals(second) || num.equals(third)) {
            continue;
        }

        if (first == null || num > first) {
            third = second;
            second = first;
            first = num;
        } else if (second == null || num > second) {
            third = second;
            second = num;
        } else if (third == null || num > third) {
            third = num;
        }
    }

    // If we found a third maximum, return it, otherwise return the maximum
    return third != null ? third : first;
}
         */
    }


    /*
    The algorithm maintains the top 3 distinct maximum values seen so far:

first = largest distinct number seen

second = second largest distinct number seen

third = third largest distinct number seen

All three start as null (meaning we haven't found them yet).

Example 1: [3, 2, 1]
Initial: first = null, second = null, third = null

Process 3:

first is null → set first = 3

State: first=3, second=null, third=null

Process 2:

Skip duplicate check: 2 not equal to any current values

2 is not > first (3) but second is null → set second = 2

State: first=3, second=2, third=null

Process 1:

Skip duplicate check: 1 not equal to any current values

1 is not > first (3) and not > second (2) but third is null → set third = 1

State: first=3, second=2, third=1

Result: third != null → return third = 1 ✅


Example 2: [1, 2]
Initial: first = null, second = null, third = null

Process 1:

first is null → set first = 1

State: first=1, second=null, third=null

Process 2:

Skip duplicate check: 2 not equal to any current values

2 > first (1) → shift values: third = second(null), second = first(1), first = 2

State: first=2, second=1, third=null

Result: third = null → return first = 2 ✅



Example 3: [2, 2, 3, 1]
Initial: first = null, second = null, third = null

Process first 2:

first is null → set first = 2

State: first=2, second=null, third=null

Process second 2:

Duplicate check: 2 equals first → continue (skip)

State unchanged: first=2, second=null, third=null

Process 3:

Skip duplicate check: 3 not equal to any current values

3 > first (2) → shift: third = second(null), second = first(2), first = 3

State: first=3, second=2, third=null

Process 1:

Skip duplicate check: 1 not equal to any current values

1 is not > first (3) and not > second (2) but third is null → set third = 1

State: first=3, second=2, third=1

Result: third != null → return third = 1 ✅
     */
}
