package Arrays.Easy;

import java.util.HashSet;

/**
 * IsUnique / Contains Duplicate - LeetCode 217
 * Write a program to check if an array is unique or not.
 * <p>
 * Example
 * <p>
 * int[] intArray = {1,2,3,4,5,6};
 * isUnique(intArray) // true
 */
public class UniqueArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,3};
        boolean result = uniqueArr(arr);
        System.out.println(result);
    }

    private static boolean uniqueArr(int[] arr) {

//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[i] == arr[j]) {
//                    return false;
//                }
//            }
//        }

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            if (set.contains(arr[i])) {
                return false;
            } else {
                set.add(arr[i]);
            }
        }
        return true;
    }
}
