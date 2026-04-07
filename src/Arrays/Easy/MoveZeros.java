package Arrays.Easy;

import java.util.Arrays;

/**
 * Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
 * <p>
 * Note that you must do this in-place without making a copy of the array.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: nums = [0,1,0,3,12]
 * Output: [1,3,12,0,0]
 * Example 2:
 * <p>
 * Input: nums = [0]
 * Output: [0]
 * <p>
 * <p>
 * Technique : Swaping the numbers, for non-zeros elements
 */
public class MoveZeros {
    static void main() {

        int[] arr = {0, 1, 0, 3, 12};
        findMoveZeros(arr);

        for (int n : arr) {
            System.out.print(n + " ");
        }

    }

    private static void findMoveZeros(int[] arr) {

        int k = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {

                int temp = arr[i];
                arr[i] = arr[k];
                arr[k] = temp;

                k++;
            }
        }
    }
}
