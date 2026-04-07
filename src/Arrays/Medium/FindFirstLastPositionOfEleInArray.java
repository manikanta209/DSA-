package Arrays.Medium;

/**
 * 34. Find First and Last Position of Element in Sorted Array
 * Medium
 * Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given target value.
 * <p>
 * If target is not found in the array, return [-1, -1].
 * <p>
 * You must write an algorithm with O(log n) runtime complexity.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: nums = [5,7,7,8,8,10], target = 8
 * Output: [3,4]
 * Example 2:
 * <p>
 * Input: nums = [5,7,7,8,8,10], target = 6
 * Output: [-1,-1]
 * Example 3:
 * <p>
 * Input: nums = [], target = 0
 * Output: [-1,-1]
 */
public class FindFirstLastPositionOfEleInArray {

    static void main() {

        int[] nums = {5};
        int target = 5;

        int[] indexes = FirstLastPositionOfElementsInArray(nums, target);

        for (int index : indexes) {
            System.out.print(index + " ");
        }

    }

    private static int[] FirstLastPositionOfElementsInArray(int[] nums, int target) {

        if (nums.length == 1) return new int[]{0,0};
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == target) {
                if (nums[i] == nums[i + 1]) {
                    return new int[]{i, i + 1};
                } else {
                    return new int[]{i, i};
                }
            }
        }
        return new int[]{-1, -1};
    }

}
