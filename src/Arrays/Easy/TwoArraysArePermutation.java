package Arrays.Easy;

/**
 * Permutation
 * Your are given two integer arrays. Write a program to check if they are permutation of each other.
 *
 * Example
 *
 * int[] array1 = {1,2,3,4,5};
 * int[] array2 = {5,1,2,3,4};
 * permutation(array1, array2)
 * Output
 *
 * true
 */
public class TwoArraysArePermutation {
    static void main() {
         int[] array1 = {1,2,3,4,5};
         int[] array2 = {5,1,2,3,4};

         boolean result = permutation(array1,array2);
         System.out.println(result);
    }

    private static boolean permutation(int[] array1, int[] array2) {

        if (array1.length != array2.length) {
            return false;
        }
        int array1Sum = 0;
        int array2Sum = 0;
        for (int i = 0; i < array1.length; i++) {
            array1Sum *= array1[i];
            array2Sum *= array2[i];
        }
        return array1Sum == array2Sum;
    }
}
