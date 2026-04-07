package Arrays.Easy;

import java.util.HashMap;

/**
 * Two Sum - LeetCode 1
 * Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target. You may assume that each input would have exactly one solution, and you may not use the same element twice.
 *
 * Examples
 *
 * Input: nums = [2,7,11,15], target = 9
 * Output: [0,1]
 * Output: Because nums[0] + nums[1] == 9, we return [0, 1]
 *
 *
 * Input: nums = [3,2,4], target = 6
 * Output: [1,2]
 */

public class TwoSumArray {
    static void main() {
        int[] array = {1,2,3,4};
        int target = 6;
        twoSum(array,target);

        HashMap<Integer,Integer> map = new HashMap<>();
        map.getOrDefault(target,0);
    }

    private static int[] twoSum(int[] array, int target) {

        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] + array[j] == target) {
                    System.out.print(i + " " + j + " ");
                    return new int[] {i,j};
                }
            }
        }
        return new int[]{};
    }
}
