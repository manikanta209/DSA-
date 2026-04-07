package Arrays.Medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MajorityElementsII {

    static void main() {

        int[] nums = {5, 2, 3, 2, 2, 2, 2, 5, 5, 5};

        findMajorityElements(nums);

    }

    private static List<Integer> findMajorityElements(int[] nums) {

        List<Integer> list = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();

        // Count the freq
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Check all elements who appear more than n/3 times

        for (int key : map.keySet()) {

            if (map.get(key) > nums.length / 3) {
                list.add(key);
                System.out.println(key);
            }

        }

        return list;

    }

}
