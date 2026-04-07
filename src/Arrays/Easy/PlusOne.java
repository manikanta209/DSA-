package Arrays.Easy;

/**
 * You are given a large integer represented as an integer array digits, where each digits[i] is the ith digit of the integer. The digits are ordered from most significant to least significant in left-to-right order. The large integer does not contain any leading 0's.
 * <p>
 * Increment the large integer by one and return the resulting array of digits.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: digits = [1,2,3]
 * Output: [1,2,4]
 * Explanation: The array represents the integer 123.
 * Incrementing by one gives 123 + 1 = 124.
 * Thus, the result should be [1,2,4].
 * Example 2:
 * <p>
 * Input: digits = [4,3,2,1]
 * Output: [4,3,2,2]
 * Explanation: The array represents the integer 4321.
 * Incrementing by one gives 4321 + 1 = 4322.
 * Thus, the result should be [4,3,2,2].
 * Example 3:
 * <p>
 * Input: digits = [9]
 * Output: [1,0]
 * Explanation: The array represents the integer 9.
 * Incrementing by one gives 9 + 1 = 10.
 * Thus, the result should be [1,0].
 */
public class PlusOne {
    static void main() {
        int[] array = {1, 2, 3, 9};
        int[] newArr = findPlusOne(array);
        for (int j : newArr) {
            System.out.print(j + " ");
        }
    }

    public static int[] findPlusOne(int[] array) {

        if (array == null || array.length == 0)
            return array;

        for (int i = (array.length - 1); i >= 0; i--) {

            if (array[i] < 9) {
                array[i]++;
                return array;
            }
            // if 9 → make 0 and carry forward --> then in the next loop increase the previous element,
            // As we are decreasing from the last
            array[i] = 0;
        }

        //If we get 999 --> 1000
        int[] result = new int[array.length + 1];
        result[0] = 1;
        return result;
    }
}
