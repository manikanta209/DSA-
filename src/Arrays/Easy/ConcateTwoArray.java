package Arrays.Easy;

/**
 * Concatenation of Array
 * Easy
 * You are given an integer array nums of length n. Create an array ans of length 2n where ans[i] == nums[i] and ans[i + n] == nums[i] for 0 <= i < n (0-indexed).
 * <p>
 * Specifically, ans is the concatenation of two nums arrays.
 * <p>
 * Return the array ans.
 * <p>
 * Example 1:
 * <p>
 * Input: nums = [1,4,1,2]
 * <p>
 * Output: [1,4,1,2,1,4,1,2]
 * Example 2:
 * <p>
 * Input: nums = [22,21,20,1]
 * <p>
 * Output: [22,21,20,1,22,21,20,1]
 */
public class ConcateTwoArray {
    static void main() {

        int[] nums = {1, 2, 3, 4};

        int[] result = findConcateOfTwoArrays(nums);
        for (int j : result) {
            System.out.print(j + " ");
        }
    }

    private static int[] findConcateOfTwoArrays(int[] nums) {

        int size = nums.length;

        int[] newArray = new int[2 * size];

        // It is just like -->  ans = nums + nums

        for (int i = 0; i < size; i++) {
            newArray[i] = nums[i];
            newArray[i + size] = nums[i];
        }

        //or
//        for(int i = 0; i < 2 * n; i++){
//            ans[i] = nums[i % n];
//        }

        return newArray;
    }
}
