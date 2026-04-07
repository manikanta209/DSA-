package Arrays.Easy;

import java.util.Arrays;

/**
 * Given an array nums of size n, return the majority element.
 * <p>
 * The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: nums = [3,2,3]
 * Output: 3
 * Example 2:
 * <p>
 * Input: nums = [2,2,1,1,1,2,2]
 * Output: 2
 *
 */
public class MajorityElement {

    static void main() {
        int[] arr = {2, 2, 1, 1, 1, 2, 2};

        int newHighest = findMajorityElement(arr);
        System.out.println(newHighest);
    }

    private static int findMajorityElement(int[] arr) {

        //1. Using the sort

//        Arrays.sort(arr);
//        return arr[arr.length/2];

        //2.  Moore Voting Algorithm : https://www.geeksforgeeks.org/theory-of-computation/boyer-moore-majority-voting-algorithm/

        int candidate = 0;
        int count = 0;

        for (int num : arr) {

            if (count == 0) {
                candidate = num;
            }

            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;


//        int highest = 0, ele = 0;
//        for (int i = 0; i < arr.length; i++) {
//            int k = 0;
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[i] == arr[j]) {
//                    k++;
//                }
//            }
//
//            if (k > highest) {
//                highest = k;
//                ele = arr[i];
//            }
//        }
//        return ele;
    }
}

