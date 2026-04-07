package Arrays.Easy;

/**
 * Missing Number
 * Write Java function called findMissingNumberInArray that takes an integer array containing n-1 unique elements from a range of 1 to n, with one missing number, and returns the missing number.
 * <p>
 * Example
 * <p>
 * myArray = {1,2,3,4,6}
 * findMissingNumberInArray(myArray, 6) // 5
 * Hint:
 * <p>
 * Use the formula (n * (n + 1)) / 2 which  calculates the sum of the first n natural numbers.
 */
public class findMissingNumberInArray {
    static void main() {
        int[] myArray = {1, 2, 3, 4, 6};
        findMissingNumberInArray(myArray);
    }

    public static int findMissingNumberInArray(int[] array) {
        //We use array.length + 1 because the array contains n-1 elements from a range of 1 to n. Adding 1 reconstructs the original n needed for the sum formula.
        int n = array.length + 1;
        int expectedSum = (n * (n + 1)) / 2;
        int actualSum = 0;

        for (int number : array) {
            actualSum += number;
        }
        return expectedSum - actualSum;
    }
}
