package Arrays.Easy;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 349. Intersection of Two Arrays
 * Easy
 * Topics
 * premium lock icon
 * Companies
 * Given two integer arrays nums1 and nums2, return an array of their intersection. Each element in the result must be unique and you may return the result in any order.
 * <p>
 * Example 1:
 * <p>
 * Input: nums1 = [1,2,2,1], nums2 = [2,2]
 * Output: [2]
 * Example 2:
 * <p>
 * Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
 * Output: [9,4]
 * Explanation: [4,9] is also accepted.
 *
 */
public class IntersectionOfArrays {
    static void main() {
        int[] nums1 = {1, 2, 3, 4, 5};
        int[] nums2 = {2, 3};
        findIntersectionOfArrays(nums1, nums2);
    }

    private static void findIntersectionOfArrays(int[] nums1, int[] nums2) {

        Set<Integer> set = new HashSet<>();
        Set<Integer> intersect = new HashSet<>();

        for (int j : nums1) {
            set.add(j);
        }

        for (int j : nums2) {
            if (set.contains(j)) {
                intersect.add(j);
            }
        }

        int[] result = new int[intersect.size()];
        int i = 0;
        for (Integer num : intersect) {
            result[i++] = num;
        }
        System.out.println(Arrays.toString(result));


//        public class Solution {
//            public int[] intersection(int[] nums1, int[] nums2) {
//                Set<Integer> set = new HashSet<>();
//                Set<Integer> intersect = new HashSet<>();
//                for (int i = 0; i < nums1.length; i++) {
//                    set.add(nums1[i]);
//                }
//                for (int i = 0; i < nums2.length; i++) {
//                    if (set.contains(nums2[i])) {
//                        intersect.add(nums2[i]);
//                    }
//                }
//                int[] result = new int[intersect.size()];
//                int i = 0;
//                for (Integer num : intersect) {
//                    result[i++] = num;
//                }
//                return result;
//            }
//        }

// Below code will display some duplicate values
//        if (nums1.length == 0 || nums2.length == 0) {
//            return;
//        }
//
//        int len1 = nums1.length;
//        int[] newArray = new int[len1];
//
//        for (int i = 0; i < nums1.length; i++) {
//            for (int j = 0; j < nums2.length; j++) {
//                if (nums1[i] == nums2[j]) {
//                    System.out.println(nums1[i] + " " + nums2[j]);
//                    newArray[i] = nums1[i];
//                }
//            }
//        }
    }
}
