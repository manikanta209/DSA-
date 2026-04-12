package TwoPointer.Medium;

import java.util.Arrays;

/**
 * You are given an integer array people where people[i] is the weight of the ith person,
 * and an infinite number of boats where each boat can carry a maximum weight of limit.
 * Each boat carries at most two people at the same time, provided the sum of the weight of those people
 * is at most limit.
 * <p>
 * Return the minimum number of boats to carry every given person.
 * <p>
 * Example 1:
 * <p>
 * Input: people = [5,1,4,2], limit = 6
 * <p>
 * Output: 2
 * Explanation:
 * First boat [5,1].
 * Second boat [4,2].
 * <p>
 * Example 2:
 * <p>
 * Input: people = [1,3,2,3,2], limit = 3
 * <p>
 * Output: 4
 * Explanation:
 * First boat [3].
 * Second boat [3].
 * Third boat [1,2].
 * Fourth boat [2].
 */
/*
✅ Correct Greedy + Two Pointer Idea
      Key Insight:
        Always try to pair:
        Lightest person + Heaviest person
        If they fit → send together
        If not → send heaviest alone
 */
public class BoatsToSavePeople {
    static void main() {
        int[] people = {1, 3, 2, 3, 2};
        int limit = 3;
       int boats = findHowManyBoats(people, limit);
        System.out.println(boats);
    }

    private static int findHowManyBoats(int[] people, int limit) {

        Arrays.sort(people);

        int left = 0 , right = people.length - 1;   //lightest //heaviest
        int boats = 0;

        while (left <= right) {
            if (people[left] + people[right] <= limit) {
                left++;     //pair them
            }
            right--;  //heaviest always goes
            boats++;   //one boat used
        }
        return boats;
    }
}
//Another solution
/*
class Solution {
    public int numRescueBoats(int[] people, int limit) {
        //1,2,4,5
        //1,2,2,3,3
        //3,3,6,7,8
        //2,1,1,1,1,3 k=5
        //i=1
        //j=4
        int left=0;
        int right=people.length-1;
        Arrays.sort(people);
        int count=0;
        while(left<=right){
            int sum=(people[left]+people[right]);
            if(sum==limit){
            count++;
            left++;
            right--;
            }else if(sum>limit){
              count++;
              right--;
            }else{
                left++;right--;
                count++;
            }
        }
        return count;
    }
}
 */
