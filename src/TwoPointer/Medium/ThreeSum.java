package TwoPointer.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/**
 * ⚙️ Algorithm Flow
 * Sort the array → helps with:
 *      duplicate handling -- If the current number is the same as the previous number, skip it — we’ve already processed this value
 *      two-pointer traversal
 * Loop i from 0 → n-3
 *      Skip duplicates for i
 *      Set:
 *          left = i + 1
 *          right = n - 1
 * While left < right:
 *      Compute sum = nums[i] + nums[left] + nums[right]
 *      If sum == 0 → store result
 *      Move pointers accordingly
 *      Skip duplicates for left and right
 */
public class ThreeSum {

    static void main() {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        System.out.println(findThreeSum(nums));
    }

    private static List<List<Integer>> findThreeSum(int[] nums) {

        List<List<Integer>> list = new ArrayList<>();

        Arrays.sort(nums);

        for (int i = 0; i < nums.length-2; i++) {

            //Skip duplicates
            if (i > 0 && nums[i] == nums[i-1]) continue;

            int left = i+1;
            int right = nums.length-1;
            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    list.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    //skip duplicates for left
                    while (left < right && nums[left] == nums[left+1]) left++;
                    
                    //skip duplicates for right
                    while (left < right && nums[right] == nums[right-1]) right--;
                    
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else  {
                    right--;
                }

            }

        }

        return list;
    }
}
